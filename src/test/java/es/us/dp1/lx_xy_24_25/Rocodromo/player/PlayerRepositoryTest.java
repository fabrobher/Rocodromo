package es.us.dp1.lx_xy_24_25.Rocodromo.player;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import es.us.dp1.lx_xy_24_25.Rocodromo.matches.Match;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.PlayerRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.Authorities;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.AuthoritiesRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.ANY)
class PlayerRepositoryTest {

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private AuthoritiesRepository authoritiesRepository;

    private Authorities playerAuthority;

    @BeforeEach
    void ensureAuthorityExists() {
        Optional<Authorities> opt = authoritiesRepository.findByName("PLAYER");
        if (opt.isPresent()) {
            playerAuthority = opt.get();
        } else {
            Authorities a = new Authorities();
            a.setAuthority("PLAYER");
            playerAuthority = authoritiesRepository.save(a);
        }
    }

    private User createUser(String username) {
        User u = new User();
        u.setUsername(username);
        u.setAuthority(playerAuthority); // persistida en @BeforeEach
        // si la entidad User requiere otros campos no nulos (playerStatus, isOnline, etc.)
        // descomenta y ajusta según la entidad:
        // u.setPlayerStatus(true);
        // u.setIsOnline(false);
        entityManager.persistAndFlush(u);
        return u;
    }

    private Match createMatch(String code) {
        Match m = new Match();
        m.setCode(code);
        entityManager.persistAndFlush(m);
        return m;
    }

    @Test
    void testFindAll_Positive() {
        User u = createUser("u-findAll");
        Match m = createMatch("CODE-ALL");

        Player p = new Player();
        p.setUsername("player-findAll");
        p.setUser(u);
        p.setMatch(m);
        playerRepository.save(p);
        entityManager.getEntityManager().flush();

        List<Player> all = playerRepository.findAll();
        assertThat(all).isNotNull();
        assertThat(all).extracting("username").contains("player-findAll");
    }

    @Test
    void testFindByPlayerName_PositiveAndNegative() {
        User u = createUser("u-name");
        Match m = createMatch("CODE-NAME");

        Player p = new Player();
        p.setUsername("player-name-test");
        p.setUser(u);
        p.setMatch(m);
        playerRepository.save(p);
        entityManager.getEntityManager().flush();

        Optional<Player> found = playerRepository.findByPlayerName("player-name-test");
        assertThat(found).isPresent();
        assertThat(found.get().getUsername()).isEqualTo("player-name-test");

        Optional<Player> notFound = playerRepository.findByPlayerName("no-such-player");
        assertThat(notFound).isNotPresent();
    }

    @Test
    void testFindByUsernameAndMatchCode_Positive() {
        User u = createUser("user-x");
        Match m = createMatch("M-001");

        Player p = new Player();
        p.setUsername("player-rel");
        p.setUser(u);
        p.setMatch(m);
        entityManager.persistAndFlush(p);

        Optional<Player> found = playerRepository.findByUsernameAndMatchCode("user-x", "M-001");
        assertThat(found).isPresent();
        assertThat(found.get().getUsername()).isEqualTo("player-rel");
    }

    @Test
    void testDeleteByUserId_and_deleteAllByMatchId() {
        User u = createUser("user-del");
        Match m = createMatch("M-DEL");

        Player p1 = new Player();
        p1.setUsername("player-del-1");
        p1.setUser(u);
        p1.setMatch(m);
        entityManager.persistAndFlush(p1);

        Player p2 = new Player();
        p2.setUsername("player-del-2");
        p2.setUser(u);
        p2.setMatch(m);
        entityManager.persistAndFlush(p2);

        // delete by user id
        playerRepository.deleteByUserId(u.getId());
        entityManager.getEntityManager().flush();
        List<Player> afterDeleteByUser = playerRepository.findAll();
        assertThat(afterDeleteByUser).noneMatch(pl -> u.getId().equals(pl.getUser() != null ? pl.getUser().getId() : null));

        // recreate one player for match deletion test
        Player p3 = new Player();
        p3.setUsername("player-del-3");
        p3.setUser(u);
        p3.setMatch(m);
        entityManager.persistAndFlush(p3);

        playerRepository.deleteAllByMatchId(m.getId());
        entityManager.getEntityManager().flush();
        List<Player> afterDeleteByMatch = playerRepository.findAll();
        assertThat(afterDeleteByMatch).noneMatch(pl -> pl.getMatch() != null && m.getId().equals(pl.getMatch().getId()));
    }
}