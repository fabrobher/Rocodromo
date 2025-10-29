package es.us.dp1.lx_xy_24_25.Rocodromo.match;

import static org.assertj.core.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.StatusGame;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.Match;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.MatchRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.PlayerRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.Authorities;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.AuthoritiesRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.UserRepository;

@DataJpaTest
class MatchRepositoryTest {

    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private AuthoritiesRepository authoritiesRepository;

    private Match match;
    private User user;

    private static final LocalDateTime TEST_START = LocalDateTime.now();
    private static final LocalDateTime TEST_FINISH = TEST_START.plusHours(1);

    @BeforeEach
    void setUp() {
        // asegurar existencia de autoridad "PLAYER" de forma robusta sin depender de métodos concretos del repo
        Optional<Authorities> playerAuthority = Optional.empty();
        for (Authorities a : authoritiesRepository.findAll()) {
            if ("PLAYER".equals(a.getAuthority())) {
                playerAuthority = Optional.of(a);
                break;
            }
        }
        if (playerAuthority.isEmpty()) {
            Authorities a = new Authorities();
            a.setAuthority("PLAYER");
            a = authoritiesRepository.save(a);
            playerAuthority = Optional.of(a);
        }

        // crear usuario
        user = new User();
        user.setUsername("testuser");
        user.setPassword("password123");
        user.setAuthority(playerAuthority.orElse(null));
        userRepository.save(user);

        // crear partida asociada al usuario
        match = new Match();
        match.setName("TestMatch");
        match.setCode("CODE123");
        match.setIsPublic(true);
        match.setStartDate(TEST_START);
        match.setEndDate(TEST_FINISH);
        match.setStatusGame(StatusGame.IN_PROGRESS);
        match.setCreator(user);
        match.setUsers(List.of(user));
        matchRepository.save(match);

        // crear jugador asociado a la partida (cubre relación players)
        Player player = new Player();
        player.setUser(user);
        player.setUsername(user.getUsername());
        player.setMatch(match);
        // usar campos existentes en Player
        player.setNumberTurns(0);
        player.setTotalErrors(0);
        player.setStartLineCrossed(false);
        player.setSticked(false);
        player.setHasTakenRopeThisTurn(false);
        playerRepository.save(player);
    }

    @Test
    void shouldFindMatchByCode() {
        Match found = matchRepository.findByCode("CODE123");
        assertThat(found).isNotNull();
        assertThat(found.getName()).isEqualTo("TestMatch");
        assertThat(found.getCreator()).isNotNull();
        assertThat(found.getCreator().getUsername()).isEqualTo("testuser");
    }

    @Test
    void shouldFindMatchByCreator_and_byCreatorId() {
        List<Match> matches = matchRepository.findByCreator(user);
        assertThat(matches).isNotEmpty();
        assertThat(matches.get(0).getCode()).isEqualTo("CODE123");

        List<Match> byCreatorId = matchRepository.findByCreatorId(user.getId());
        assertThat(byCreatorId).isNotEmpty();
        assertThat(byCreatorId.get(0).getId()).isEqualTo(match.getId());
    }

    @Test
    void shouldSaveAndDeleteTransientMatch() {
        Match newMatch = new Match();
        newMatch.setName("SecondMatch");
        newMatch.setCode("SECOND01");
        newMatch.setIsPublic(false);
        newMatch.setStartDate(TEST_START);
        newMatch.setEndDate(TEST_FINISH);
        newMatch.setCreator(user);
        // no players asociados para evitar FK constraints al borrar
        matchRepository.save(newMatch);

        Match found = matchRepository.findByCode("SECOND01");
        assertThat(found).isNotNull();

        matchRepository.delete(found);

        Match deleted = matchRepository.findByCode("SECOND01");
        assertThat(deleted).isNull();
    }

    @Test
    void shouldReturnNullWhenCodeNotFound() {
        Match notFound = matchRepository.findByCode("UNKNOWN");
        assertThat(notFound).isNull();
    }

    @Test
    void shouldFindMatchById() {
        Optional<Match> found = matchRepository.findMatchById(match.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getCode()).isEqualTo("CODE123");
    }

    @Test
    void shouldFindAll_and_users_relation() {
        List<Match> all = matchRepository.findAll();
        assertThat(all).isNotEmpty();
        assertThat(all).anyMatch(m -> "TestMatch".equals(m.getName()));

        Match loaded = matchRepository.findByCode("CODE123");
        assertThat(loaded.getUsers()).isNotNull();
        assertThat(loaded.getUsers()).anyMatch(u -> "testuser".equals(u.getUsername()));
    }

    @Test
    void deleteByCreatorId_removes_matches_of_creator_only() {
        // crear otra partida del mismo creador
        Match another = new Match();
        another.setName("ThirdMatch");
        another.setCode("THIRD01");
        another.setIsPublic(false);
        another.setStartDate(TEST_START);
        another.setEndDate(TEST_FINISH);
        another.setCreator(user);
        matchRepository.save(another);

        List<Match> before = matchRepository.findByCreatorId(user.getId());
        assertThat(before).hasSizeGreaterThanOrEqualTo(2);

        // eliminar primero los players que referencian esas partidas para evitar violación de FK
        playerRepository.deleteAll();
        List<Player> playersToDelete = playerRepository.findAll().stream()
            .filter(p -> p.getMatch() != null
                      && p.getMatch().getCreator() != null
                      && p.getMatch().getCreator().getId().equals(user.getId()))
            .toList();
        if (!playersToDelete.isEmpty()) {
            playerRepository.deleteAll(playersToDelete);
        }

        // ahora sí se pueden borrar las matches por creator
        matchRepository.deleteByCreatorId(user.getId());

        List<Match> after = matchRepository.findByCreatorId(user.getId());
        assertThat(after).isEmpty();
    }

    @Test
    void match_shouldFinishNow_logic() {
        Match local = new Match();

        local.setFinalRound(false);
        local.setTurnsToEnd(2);
        assertThat(local.shouldFinishNow(List.of())).isFalse();

        local.setFinalRound(true);
        local.setTurnsToEnd(2);
        assertThat(local.shouldFinishNow(null)).isFalse();
        assertThat(local.shouldFinishNow(List.of())).isFalse();

        Player p1 = new Player();
        p1.setNumberTurns(2);
        p1.setSticked(false);
        p1.setStartLineCrossed(false);
        p1.setHasTakenRopeThisTurn(false);

        Player p2 = new Player();
        p2.setNumberTurns(3);
        p2.setSticked(false);
        p2.setStartLineCrossed(false);
        p2.setHasTakenRopeThisTurn(false);

        local.setTurnsToEnd(2);
        assertThat(local.shouldFinishNow(List.of(p1, p2))).isTrue();

        Player p3 = new Player();
        p3.setNumberTurns(0);
        p3.setSticked(true);
        p3.setStartLineCrossed(false);
        p3.setHasTakenRopeThisTurn(false);

        local.setTurnsToEnd(5);
        assertThat(local.shouldFinishNow(List.of(p2, p3))).isFalse();

        local.setTurnsToEnd(3);
        assertThat(local.shouldFinishNow(List.of(p2, p3))).isTrue();
    }
}