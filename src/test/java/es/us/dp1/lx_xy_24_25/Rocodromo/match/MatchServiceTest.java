package es.us.dp1.lx_xy_24_25.Rocodromo.match;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.StatusGame;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.Gameboard;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.GameboardRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.HoldRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.Match;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.MatchRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.MatchService;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.PlayerRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.RopeRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.Authorities;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.AuthoritiesRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.UserRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.UserService;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.StageRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;

@SpringBootTest
@Transactional
class MatchServiceTest {

    @Autowired
    private MatchService matchService;

    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private GameboardRepository gameboardRepository;

    @Autowired
    private RopeRepository ropeRepository;

    @Autowired
    private AuthoritiesRepository authoritiesRepository;

    @Autowired
    private HoldRepository holdRepository;

    @Autowired
    private StageRepository stageRepository;

    @MockBean
    private UserService userService; // mocked because MatchService depends on it for some flows


    @Test
    void delete_removes_existing_match() {
        Match m = new Match();
        m.setName("toDelete");
        m.setCode("DEL-UNIT");
        m.setStartDate(LocalDateTime.now());
        m.setEndDate(LocalDateTime.now().plusHours(1));
        m = matchRepository.save(m);

        Integer id = m.getId();
        assertThat(matchRepository.findById(id)).isPresent();

        matchService.delete(id);

        assertThat(matchRepository.findById(id)).isEmpty();
    }

    @Test
    void deleteById_removes_existing_match() {
        Match m = new Match();
        m.setName("toDeleteById");
        m.setCode("DELBYID");
        m.setStartDate(LocalDateTime.now());
        m.setEndDate(LocalDateTime.now().plusHours(1));
        m = matchRepository.save(m);

        Integer id = m.getId();
        assertThat(matchRepository.findById(id)).isPresent();

        matchService.deleteById(id);

        assertThat(matchRepository.findById(id)).isEmpty();
    }

    @Test
    void initializeFirstTurn_sets_creator_active_and_current_turn_player() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User creator = new User();
        creator.setUsername("creator_init");
        creator.setPassword("pwd");
        creator.setAuthority(auth);
        creator = userRepository.save(creator);

        Match m = new Match();
        m.setName("matchInit");
        m.setCode("INIT01");
        m.setStartDate(LocalDateTime.now());
        m.setEndDate(LocalDateTime.now().plusHours(1));
        m.setCreator(creator);
        // ensure mutable list
        m.setPlayers(new ArrayList<>());
        m = matchRepository.save(m);

        Player creatorPlayer = new Player();
        creatorPlayer.setUser(creator);
        creatorPlayer.setUsername(creator.getUsername());
        creatorPlayer.setMatch(m);
        creatorPlayer.setPlayerState(PlayerActions.PREPARING);
        creatorPlayer = playerRepository.save(creatorPlayer);

        // attach player to match and persist using a mutable list
        m.getPlayers().add(creatorPlayer);
        matchRepository.save(m);

        Match returned = matchService.initializeFirstTurn(m);

        Player loadedPlayer = playerRepository.findById(creatorPlayer.getId()).orElseThrow();
        Match loadedMatch = matchRepository.findById(m.getId()).orElseThrow();

        assertThat(loadedPlayer.getPlayerState()).isEqualTo(PlayerActions.ACTIVE);
        assertThat(loadedMatch.getCurrentTurnPlayer()).isNotNull();
        assertThat(loadedMatch.getCurrentTurnPlayer().getId()).isEqualTo(loadedPlayer.getId());
        assertThat(returned.getId()).isEqualTo(loadedMatch.getId());
    }

    @Test
    void changeTurn_advances_to_next_player_and_updates_states() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User u1 = new User();
        u1.setUsername("u1_change");
        u1.setPassword("pwd");
        u1.setAuthority(auth);
        u1 = userRepository.save(u1);

        User u2 = new User();
        u2.setUsername("u2_change");
        u2.setPassword("pwd");
        u2.setAuthority(auth);
        u2 = userRepository.save(u2);

        Match m = new Match();
        m.setName("matchChange");
        m.setCode("CHG01");
        m.setStartDate(LocalDateTime.now());
        m.setEndDate(LocalDateTime.now().plusHours(1));
        // ensure mutable players list
        m.setPlayers(new ArrayList<>());
        m = matchRepository.save(m);

        Player p1 = new Player();
        p1.setUser(u1);
        p1.setUsername(u1.getUsername());
        p1.setMatch(m);
        p1.setPlayerState(PlayerActions.ACTIVE);
        p1.setNumberTurns(0);
        p1.setClimbsThisTurn(2);
        p1 = playerRepository.save(p1);

        Player p2 = new Player();
        p2.setUser(u2);
        p2.setUsername(u2.getUsername());
        p2.setMatch(m);
        p2.setPlayerState(PlayerActions.WAITING);
        p2.setNumberTurns(0);
        p2.setClimbsThisTurn(1);
        p2 = playerRepository.save(p2);

        // attach players using mutable list
        m.getPlayers().add(p1);
        m.getPlayers().add(p2);
        m.setCurrentTurnPlayer(p1);
        matchRepository.save(m);

        Match out = matchService.changeTurn(m);

        Player afterP1 = playerRepository.findById(p1.getId()).orElseThrow();
        Player afterP2 = playerRepository.findById(p2.getId()).orElseThrow();
        Match afterMatch = matchRepository.findById(m.getId()).orElseThrow();

        assertThat(afterP1.getPlayerState()).isEqualTo(PlayerActions.WAITING);
        assertThat(afterP1.getNumberTurns()).isGreaterThanOrEqualTo(1);
        assertThat(afterP1.getClimbsThisTurn()).isZero();
        assertThat(afterP2.getPlayerState()).isEqualTo(PlayerActions.ACTIVE);
        assertThat(afterP2.getClimbsThisTurn()).isZero();
        assertThat(afterMatch.getCurrentTurnPlayer().getId()).isEqualTo(afterP2.getId());
        assertThat(out.getCurrentTurnPlayer().getId()).isEqualTo(afterP2.getId());
    }


    @Test
    void setPlayerStateInMatch_allows_same_user_and_saves_player() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User current = new User();
        current.setUsername("testuser_state");
        current.setPassword("pwd");
        current.setAuthority(auth);
        current = userRepository.save(current);

        Match m = new Match();
        m.setName("stateMatch");
        m.setCode("STATE01");
        m.setStatusGame(StatusGame.IN_PROGRESS);
        m.setStartDate(LocalDateTime.now());
        m.setEndDate(LocalDateTime.now().plusHours(1));
        m.setPlayers(new ArrayList<>());
        m = matchRepository.save(m);

        Player currentPlayer = new Player();
        currentPlayer.setUser(current);
        currentPlayer.setUsername(current.getUsername());
        currentPlayer.setMatch(m);
        currentPlayer.setPlayerState(PlayerActions.ACTIVE);
        currentPlayer.setRopesInventory(new ArrayList<>());
        currentPlayer = playerRepository.save(currentPlayer);

        // attach player and set as current turn player
        m.getPlayers().add(currentPlayer);
        m.setCurrentTurnPlayer(currentPlayer);
        matchRepository.save(m);

        // mock current user
        when(userService.findCurrentUser()).thenReturn(current);

        Player out = matchService.setPlayerStateInMatch("STATE01", PlayerActions.PREPARING);

        assertThat(out.getId()).isEqualTo(currentPlayer.getId());
        Player loaded = playerRepository.findById(currentPlayer.getId()).orElseThrow();
        assertThat(loaded.getPlayerState()).isEqualTo(PlayerActions.PREPARING);
    }

    @Test
    void setPlayerStateInMatch_throws_when_trying_climb_without_rope() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User current = new User();
        current.setUsername("testuser_climb");
        current.setPassword("pwd");
        current.setAuthority(auth);
        current = userRepository.save(current);

        Match m = new Match();
        m.setName("climbMatch");
        m.setCode("CLMB01");
        m.setStatusGame(StatusGame.IN_PROGRESS);
        m.setStartDate(LocalDateTime.now());
        m.setEndDate(LocalDateTime.now().plusHours(1));
        m.setPlayers(new ArrayList<>());
        m = matchRepository.save(m);

        Player currentPlayer = new Player();
        currentPlayer.setUser(current);
        currentPlayer.setUsername(current.getUsername());
        currentPlayer.setMatch(m);
        currentPlayer.setPlayerState(PlayerActions.ACTIVE);
        currentPlayer.setStartLineCrossed(true);
        currentPlayer.setRopesInventory(new ArrayList<>());
        currentPlayer = playerRepository.save(currentPlayer);

        m.getPlayers().add(currentPlayer);
        m.setCurrentTurnPlayer(currentPlayer);
        matchRepository.save(m);

        when(userService.findCurrentUser()).thenReturn(current);

        assertThatThrownBy(() -> matchService.setPlayerStateInMatch("CLMB01", PlayerActions.CLIMBING))
            .isInstanceOf(IllegalStateException.class)
            .hasMessageContaining("You need at least one rope to start climbing");
    }


    @Test
    void assignShortestRopeToCurrentPlayer_assigns_rope_and_updates_entities() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User current = new User();
        current.setUsername("rope_user");
        current.setPassword("pwd");
        current.setAuthority(auth);
        current = userRepository.save(current);

        // create gameboard
        Gameboard gb = new Gameboard();
        gb.setRopes(new ArrayList<>());
        gb = gameboardRepository.save(gb);

        // create two ropes (lengths must satisfy validation constraints)
        Rope r1 = new Rope();
        r1.setName("short-rope");
        r1.setLength(10.0);
        r1.setNumberCarabiners(2);
        r1.setRopeColor(es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color.RED);
        r1.setGameboard(gb);
        r1 = ropeRepository.save(r1);
        final Integer r1Id = r1.getId(); // make id effectively final for lambdas

        Rope r2 = new Rope();
        r2.setName("long-rope");
        r2.setLength(20.0);
        r2.setNumberCarabiners(0);
        r2.setRopeColor(es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color.RED);
        r2.setGameboard(gb);
        r2 = ropeRepository.save(r2);
        final Integer r2Id = r2.getId();

        // ensure gameboard contains ropes
        gb.getRopes().clear();
        gb.getRopes().add(r1);
        gb.getRopes().add(r2);
        gb = gameboardRepository.save(gb);

        // create match and player
        Match m = new Match();
        m.setName("ropeMatch");
        m.setCode("ROPE01");
        m.setStatusGame(StatusGame.IN_PROGRESS);
        m.setStartDate(LocalDateTime.now());
        m.setEndDate(LocalDateTime.now().plusHours(1));
        m.setGameboard(gb);
        m.setPlayers(new ArrayList<>());
        m = matchRepository.save(m);

        Player currentPlayer = new Player();
        currentPlayer.setUser(current);
        currentPlayer.setUsername(current.getUsername());
        currentPlayer.setMatch(m);
        currentPlayer.setPlayerState(PlayerActions.PREPARING);
        currentPlayer.setRopesInventory(new ArrayList<>());
        currentPlayer.setNumberCarabiners(0);
        currentPlayer.setHasTakenRopeThisTurn(false);
        currentPlayer = playerRepository.save(currentPlayer);

        // attach player and set as current turn player
        m.getPlayers().add(currentPlayer);
        m.setCurrentTurnPlayer(currentPlayer);
        matchRepository.save(m);

        // mock current authenticated user
        when(userService.findCurrentUser()).thenReturn(current);

        // call service
        Rope selected = matchService.assignShortestRopeToCurrentPlayer(m.getCode(), es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color.RED);

        // reload entities
        Player reloadedPlayer = playerRepository.findById(currentPlayer.getId()).orElseThrow();
        Gameboard reloadedGb = gameboardRepository.findById(gb.getId()).orElseThrow();
        Rope reloadedSelected = ropeRepository.findById(selected.getId()).orElseThrow();

        // assertions
        assertThat(reloadedSelected.getId()).isEqualTo(r1Id); // shortest selected
        assertThat(reloadedSelected.getNumberCarabiners()).isEqualTo(0); // carabiners moved to player
        assertThat(reloadedPlayer.getRopesInventory()).anyMatch(r -> r.getId().equals(r1Id));
        assertThat(reloadedPlayer.isHasTakenRopeThisTurn()).isFalse();
        assertThat(reloadedGb.getRopes()).noneMatch(r -> r.getId().equals(r1Id));
    }




    @Test
    void assignLongerRopeBasedOnCarabiners_selects_correct_longer_rope() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User current = new User();
        current.setUsername("rope_long_user");
        current.setPassword("pwd");
        current.setAuthority(auth);
        current = userRepository.save(current);

        // create gameboard
        Gameboard gb = new Gameboard();
        gb.setRopes(new ArrayList<>());
        gb = gameboardRepository.save(gb);

        // create three ropes of same color, ascending lengths
        Rope r1 = new Rope(); // shortest, has 2 carabiners -> will pick index 2
        r1.setName("short");
        r1.setLength(10.0);
        r1.setNumberCarabiners(2);
        r1.setRopeColor(Color.RED);
        r1.setGameboard(gb);
        r1 = ropeRepository.save(r1);
        final Integer r1Id = r1.getId();

        Rope r2 = new Rope();
        r2.setName("mid");
        r2.setLength(15.0);
        r2.setNumberCarabiners(0);
        r2.setRopeColor(Color.RED);
        r2.setGameboard(gb);
        r2 = ropeRepository.save(r2);
        final Integer r2Id = r2.getId();

        Rope r3 = new Rope(); // expected chosen (index 2)
        r3.setName("long");
        r3.setLength(20.0);
        r3.setNumberCarabiners(1);
        r3.setRopeColor(Color.RED);
        r3.setGameboard(gb);
        r3 = ropeRepository.save(r3);
        final Integer r3Id = r3.getId(); // make id effectively final for lambdas

        // attach ropes to gameboard and persist
        gb.getRopes().clear();
        gb.getRopes().add(r1);
        gb.getRopes().add(r2);
        gb.getRopes().add(r3);
        gb = gameboardRepository.save(gb);

        // create match and player (current turn)
        Match m = new Match();
        m.setName("longPickMatch");
        m.setCode("LONG01");
        m.setStatusGame(StatusGame.IN_PROGRESS);
        m.setGameboard(gb);
        m.setPlayers(new ArrayList<>());
        m = matchRepository.save(m);

        Player player = new Player();
        player.setUser(current);
        player.setUsername(current.getUsername());
        player.setMatch(m);
        player.setPlayerState(PlayerActions.PREPARING);
        player.setRopesInventory(new ArrayList<>());
        player.setNumberCarabiners(0); // will gain carabiners from chosen rope
        player.setHasTakenRopeThisTurn(false);
        player = playerRepository.save(player);

        m.getPlayers().add(player);
        m.setCurrentTurnPlayer(player);
        matchRepository.save(m);

        when(userService.findCurrentUser()).thenReturn(current);

        Rope chosen = matchService.assignLongerRopeBasedOnCarabiners(m.getCode(), Color.RED);

        Player reloadedPlayer = playerRepository.findById(player.getId()).orElseThrow();
        Gameboard reloadedGb = gameboardRepository.findById(gb.getId()).orElseThrow();
        Rope reloadedChosen = ropeRepository.findById(chosen.getId()).orElseThrow();

        // chosen should be r3 (index 2) and its carabiners moved to player
        assertThat(reloadedChosen.getId()).isEqualTo(r3Id);
        assertThat(reloadedChosen.getNumberCarabiners()).isEqualTo(0);
        assertThat(reloadedPlayer.getNumberCarabiners()).isEqualTo(1);
        assertThat(reloadedPlayer.getRopesInventory()).anyMatch(r -> r.getId().equals(r3Id));
        assertThat(reloadedPlayer.isHasTakenRopeThisTurn()).isFalse();
        assertThat(reloadedGb.getRopes()).noneMatch(r -> r.getId().equals(r3Id));
    }

    @ParameterizedTest
    @ValueSource(ints = {3, 4})
    void assignLongerRopeBasedOnCarabiners_rejectsFullInventory(int inventorySize) {
        Match match = createClimbingMatch("FULL01", inventorySize);
        Player player = match.getCurrentTurnPlayer();
        Gameboard gameboard = match.getGameboard();
        gameboard.getRopes().add(createRope(gameboard, 10.0, 1));
        gameboard.getRopes().add(createRope(gameboard, 20.0, 0));
        matchService.setPlayerStateInMatch(match.getCode(), PlayerActions.PREPARING);

        assertThatThrownBy(() -> matchService.assignLongerRopeBasedOnCarabiners(match.getCode(), Color.GREEN))
            .isInstanceOf(IllegalStateException.class)
            .hasMessageContaining("maximum number of ropes");
        assertThat(player.getRopesInventory()).hasSize(inventorySize);
        assertThat(gameboard.getRopes()).hasSize(2);
    }

    @Test
    void addCarabinerToShortestRope_updates_counts_and_saves() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User current = new User();
        current.setUsername("add_car_user");
        current.setPassword("pwd");
        current.setAuthority(auth);
        current = userRepository.save(current);

        // create gameboard with 3 ropes
        Gameboard gb = new Gameboard();
        gb.setRopes(new ArrayList<>());
        gb = gameboardRepository.save(gb);

        Rope r1 = new Rope(); // shortest, will receive a carabiner
        r1.setName("short");
        r1.setLength(10.0);
        r1.setNumberCarabiners(0);
        r1.setRopeColor(Color.BLUE);
        r1.setGameboard(gb);
        r1 = ropeRepository.save(r1);

        Rope r2 = new Rope();
        r2.setName("mid");
        r2.setLength(15.0);
        r2.setNumberCarabiners(0);
        r2.setRopeColor(Color.BLUE);
        r2.setGameboard(gb);
        r2 = ropeRepository.save(r2);

        Rope r3 = new Rope();
        r3.setName("long");
        r3.setLength(20.0);
        r3.setNumberCarabiners(0);
        r3.setRopeColor(Color.BLUE);
        r3.setGameboard(gb);
        r3 = ropeRepository.save(r3);

        gb.getRopes().clear();
        gb.getRopes().add(r1);
        gb.getRopes().add(r2);
        gb.getRopes().add(r3);
        gb = gameboardRepository.save(gb);

        // create match and player with carabiners available
        Match m = new Match();
        m.setName("addCarMatch");
        m.setCode("ADD01");
        m.setStatusGame(StatusGame.IN_PROGRESS);
        m.setGameboard(gb);
        m.setPlayers(new ArrayList<>());
        m = matchRepository.save(m);

        Player player = new Player();
        player.setUser(current);
        player.setUsername(current.getUsername());
        player.setMatch(m);
        player.setPlayerState(PlayerActions.PREPARING);
        player.setRopesInventory(new ArrayList<>());
        player.setNumberCarabiners(2);
        player = playerRepository.save(player);

        m.getPlayers().add(player);
        m.setCurrentTurnPlayer(player);
        matchRepository.save(m);

        when(userService.findCurrentUser()).thenReturn(current);

        Rope updated = matchService.addCarabinerToShortestRope(m.getCode(), Color.BLUE);

        Rope reloaded = ropeRepository.findById(updated.getId()).orElseThrow();
        Player reloadedPlayer = playerRepository.findById(player.getId()).orElseThrow();

        assertThat(reloaded.getId()).isEqualTo(r1.getId());
        assertThat(reloaded.getNumberCarabiners()).isEqualTo(1);
        assertThat(reloadedPlayer.getNumberCarabiners()).isEqualTo(1); // decremented by 1
    }


    // delete Rope
    @Test
    void deleteShortestRopeFromCurrentPlayer_returns_rope_and_updates_gameboard() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User current = new User();
        current.setUsername("del_rope_user");
        current.setPassword("pwd");
        current.setAuthority(auth);
        current = userRepository.save(current);

        // create gameboard
        Gameboard gb = new Gameboard();
        gb.setRopes(new ArrayList<>());
        gb = gameboardRepository.save(gb);

        // create two ropes of same color and give them to the player inventory
        Rope pr1 = new Rope();
        pr1.setName("p_short");
        pr1.setLength(10.0); // <-- ajustado a 10.0 para cumplir la restricción @DecimalMin("10.0")
        pr1.setNumberCarabiners(0);
        pr1.setRopeColor(Color.PURPLE);
        pr1 = ropeRepository.save(pr1);
        final Integer pr1Id = pr1.getId();

        Rope pr2 = new Rope();
        pr2.setName("p_long");
        pr2.setLength(12.0);
        pr2.setNumberCarabiners(0);
        pr2.setRopeColor(Color.PURPLE);
        pr2 = ropeRepository.save(pr2);
        final Integer pr2Id = pr2.getId();

        Match m = new Match();
        m.setName("delMatch");
        m.setCode("DELROP");
        m.setStatusGame(StatusGame.IN_PROGRESS);
        m.setGameboard(gb);
        m.setPlayers(new ArrayList<>());
        m = matchRepository.save(m);

        Player player = new Player();
        player.setUser(current);
        player.setUsername(current.getUsername());
        player.setMatch(m);
        player.setPlayerState(PlayerActions.PREPARING);
        List<Rope> inv = new ArrayList<>();
        inv.add(pr1);
        inv.add(pr2);
        player.setRopesInventory(inv);
        player = playerRepository.save(player);

        m.getPlayers().add(player);
        m.setCurrentTurnPlayer(player);
        matchRepository.save(m);

        when(userService.findCurrentUser()).thenReturn(current);

        Rope returned = matchService.deleteShortestRopeFromCurrentPlayer(m.getCode(), Color.PURPLE);

        Player reloadedPlayer = playerRepository.findById(player.getId()).orElseThrow();
        Gameboard reloadedGb = gameboardRepository.findById(gb.getId()).orElseThrow();

        assertThat(returned.getId()).isEqualTo(pr1Id);
        assertThat(reloadedPlayer.getRopesInventory()).noneMatch(r -> r.getId().equals(pr1Id));
        assertThat(reloadedGb.getRopes()).anyMatch(r -> r.getId().equals(pr1Id));
    }


    // Movement
    @Test
    void movePlayerToHold_countsFreeStartAndEndsTurnAfterThirdClimb() {
        Match match = createClimbingMatch("THREE01", 3);
        Player player = match.getCurrentTurnPlayer();
        Player nextPlayer = match.getPlayers().get(1);
        Hold startingHold = createHold("starting", 12.0, Color.GREEN);
        Hold secondHold = createHold("second", 20.0, Color.GREEN);
        Hold thirdHold = createHold("third", 30.0, Color.GREEN);
        Hold wrongColor = createHold("wrong color", 22.0, Color.BLUE);

        matchService.setPlayerStateInMatch(match.getCode(), PlayerActions.CLIMBING);
        matchService.movePlayerToHold(match.getCode(), player.getUsername(), startingHold.getId());

        assertThat(player.getClimbsThisTurn()).isEqualTo(1);
        assertThat(player.getRopesInventory()).hasSize(3);
        assertThat(match.getCurrentTurnPlayer()).isEqualTo(player);
        assertThat(player.getPlayerState()).isEqualTo(PlayerActions.CLIMBING);

        assertThatThrownBy(() -> matchService.movePlayerToHold(match.getCode(), player.getUsername(), wrongColor.getId()))
            .isInstanceOf(IllegalStateException.class)
            .hasMessageContaining("1/3 failed attempts");
        assertThat(player.getClimbsThisTurn()).isEqualTo(1);

        matchService.movePlayerToHold(match.getCode(), player.getUsername(), secondHold.getId());

        assertThat(player.getClimbsThisTurn()).isEqualTo(2);
        assertThat(player.getTotalErrors()).isZero();
        assertThat(player.getRopesInventory()).hasSize(2);
        assertThat(match.getCurrentTurnPlayer()).isEqualTo(player);
        assertThat(player.getNumberTurns()).isZero();

        matchService.movePlayerToHold(match.getCode(), player.getUsername(), thirdHold.getId());

        assertThat(player.getCurrentHold()).isEqualTo(thirdHold);
        assertThat(player.getRopesInventory()).hasSize(1);
        assertThat(match.getGameboard().getRopes()).hasSize(2);
        assertThat(player.getClimbsThisTurn()).isZero();
        assertThat(player.getNumberTurns()).isEqualTo(1);
        assertThat(match.getCurrentTurnPlayer()).isEqualTo(nextPlayer);
    }

    @Test
    void movePlayerToHold_allowsFreeStartWithoutRopesAndAutomaticallyEndsTurn() {
        Match match = createClimbingMatch("FREE01", 0);
        Player player = match.getCurrentTurnPlayer();
        Player nextPlayer = match.getPlayers().get(1);
        Hold startingHold = createHold("free start", 15.0, Color.GREEN);

        matchService.setPlayerStateInMatch(match.getCode(), PlayerActions.CLIMBING);
        matchService.movePlayerToHold(match.getCode(), player.getUsername(), startingHold.getId());

        assertThat(player.isStartLineCrossed()).isTrue();
        assertThat(player.getCurrentHold()).isEqualTo(startingHold);
        assertThat(player.getRopesInventory()).isEmpty();
        assertThat(player.getNumberTurns()).isEqualTo(1);
        assertThat(match.getCurrentTurnPlayer()).isEqualTo(nextPlayer);
    }

    @Test
    void endTurn_passesTurnAfterSuccessfulClimb() {
        Match match = createClimbingMatch("END01", 1);
        Player player = match.getCurrentTurnPlayer();
        Player nextPlayer = match.getPlayers().get(1);
        Hold startingHold = createHold("voluntary end", 12.0, Color.GREEN);

        matchService.setPlayerStateInMatch(match.getCode(), PlayerActions.CLIMBING);
        matchService.movePlayerToHold(match.getCode(), player.getUsername(), startingHold.getId());
        matchService.endTurn(match.getCode());

        assertThat(match.getCurrentTurnPlayer()).isEqualTo(nextPlayer);
        assertThat(player.getRopesInventory()).hasSize(1);
        assertThat(player.getClimbsThisTurn()).isZero();
        assertThat(player.getNumberTurns()).isEqualTo(1);
    }

    @Test
    void endTurn_passesTurnDuringPreparationWithoutTakingARope() {
        Match match = createClimbingMatch("END04", 3);
        Player player = match.getCurrentTurnPlayer();
        Player nextPlayer = match.getPlayers().get(1);
        List<Rope> inventory = List.copyOf(player.getRopesInventory());
        matchService.setPlayerStateInMatch(match.getCode(), PlayerActions.PREPARING);

        matchService.endTurn(match.getCode());

        assertThat(match.getCurrentTurnPlayer()).isEqualTo(nextPlayer);
        assertThat(nextPlayer.getPlayerState()).isEqualTo(PlayerActions.ACTIVE);
        assertThat(player.getPlayerState()).isEqualTo(PlayerActions.WAITING);
        assertThat(player.getRopesInventory()).containsExactlyElementsOf(inventory);
        assertThat(player.getNumberTurns()).isEqualTo(1);
    }

    @Test
    void endTurn_rejectsWhenNoActionWasChosen() {
        Match match = createClimbingMatch("END05", 1);
        Player player = match.getCurrentTurnPlayer();

        assertThatThrownBy(() -> matchService.endTurn(match.getCode()))
            .isInstanceOf(IllegalStateException.class);
        assertThat(match.getCurrentTurnPlayer()).isEqualTo(player);
        assertThat(player.getNumberTurns()).isZero();
    }

    @Test
    void endTurn_rejectsClimbingWhenNoClimbHasSucceeded() {
        Match match = createClimbingMatch("END02", 1);
        Player player = match.getCurrentTurnPlayer();
        matchService.setPlayerStateInMatch(match.getCode(), PlayerActions.CLIMBING);

        assertThatThrownBy(() -> matchService.endTurn(match.getCode()))
            .isInstanceOf(IllegalStateException.class);
        assertThat(match.getCurrentTurnPlayer()).isEqualTo(player);
        assertThat(player.getNumberTurns()).isZero();
    }

    @Test
    void endTurn_rejectsAnotherPlayer() {
        Match match = createClimbingMatch("END03", 1);
        Player player = match.getCurrentTurnPlayer();
        Hold startingHold = createHold("another player", 12.0, Color.GREEN);
        matchService.setPlayerStateInMatch(match.getCode(), PlayerActions.CLIMBING);
        matchService.movePlayerToHold(match.getCode(), player.getUsername(), startingHold.getId());
        when(userService.findCurrentUser()).thenReturn(match.getPlayers().get(1).getUser());

        assertThatThrownBy(() -> matchService.endTurn(match.getCode()))
            .isInstanceOf(IllegalStateException.class);
        assertThat(match.getCurrentTurnPlayer()).isEqualTo(player);
        assertThat(player.getClimbsThisTurn()).isEqualTo(1);
    }

    @Test
    void movePlayerToHold_firstMove_above15_throws() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User u1 = new User();
        u1.setUsername("mover3");
        u1.setPassword("pwd");
        u1.setAuthority(auth);
        final User savedU1 = userRepository.save(u1);

        Gameboard gb = new Gameboard();
        gb.setRopes(new ArrayList<>());
        gb = gameboardRepository.save(gb);

        final Match m = new Match();
        m.setName("moveMatch2");
        m.setCode("MOVE02");
        m.setStatusGame(StatusGame.IN_PROGRESS);
        m.setGameboard(gb);
        m.setPlayers(new ArrayList<>());
        final Match savedM = matchRepository.save(m);

        Player p1 = new Player();
        p1.setUser(savedU1);
        p1.setUsername(savedU1.getUsername());
        p1.setMatch(savedM);
        p1.setPlayerState(PlayerActions.CLIMBING);
        p1.setRopesInventory(new ArrayList<>());
        p1.setStartLineCrossed(false);
        p1 = playerRepository.save(p1);

        savedM.getPlayers().add(p1);
        savedM.setCurrentTurnPlayer(p1);
        matchRepository.save(savedM);

        final Hold high = new Hold();
        high.setName("high_hold"); // <-- added name to satisfy @NotNull/@NotBlank
        high.setPosition_x(0.0);
        high.setPosition_y(16.0); // above 15.0
        high.setIsThereAPlayer(false);
        high.setHoldColor(Color.BLUE);
        final Hold savedHigh = holdRepository.save(high);

        when(userService.findCurrentUser()).thenReturn(savedU1);

        assertThatThrownBy(() -> matchService.movePlayerToHold(savedM.getCode(), savedU1.getUsername(), savedHigh.getId()))
            .isInstanceOf(IllegalStateException.class)
            .hasMessageContaining("First climb is limited to holds at or below 15 meters");
    }

    @Test
    void movePlayerToHold_withRope_succeeds_removeRopeFromPlayer_and_addToGameboard() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User u1 = new User();
        u1.setUsername("mover4");
        u1.setPassword("pwd");
        u1.setAuthority(auth);
        final User savedU1 = userRepository.save(u1);

        User u2 = new User();
        u2.setUsername("mover5");
        u2.setPassword("pwd");
        u2.setAuthority(auth);
        final User savedU2 = userRepository.save(u2);

        Gameboard gb = new Gameboard();
        gb.setRopes(new ArrayList<>());
        gb = gameboardRepository.save(gb);

        final Match m = new Match();
        m.setName("moveMatch3");
        m.setCode("MOVE03");
        m.setStatusGame(StatusGame.IN_PROGRESS);
        m.setGameboard(gb);
        m.setPlayers(new ArrayList<>());
        final Match savedM = matchRepository.save(m);

        Player p1 = new Player();
        p1.setUser(savedU1);
        p1.setUsername(savedU1.getUsername());
        p1.setMatch(savedM);
        p1.setPlayerState(PlayerActions.CLIMBING);
        p1.setRopesInventory(new ArrayList<>());
        p1.setStartLineCrossed(true); // already crossed, must use rope
        p1 = playerRepository.save(p1);

        Player p2 = new Player();
        p2.setUser(savedU2);
        p2.setUsername(savedU2.getUsername());
        p2.setMatch(savedM);
        p2.setPlayerState(PlayerActions.WAITING);
        p2.setRopesInventory(new ArrayList<>());
        p2 = playerRepository.save(p2);

        savedM.getPlayers().add(p1);
        savedM.getPlayers().add(p2);
        savedM.setCurrentTurnPlayer(p1);
        matchRepository.save(savedM);

        // create rope in player's inventory long enough
        final Rope rope = new Rope();
        rope.setName("usable");
        rope.setLength(30.0);
        rope.setNumberCarabiners(0);
        rope.setRopeColor(Color.GREEN);
        rope.setGameboard(gb);
        final Rope savedRope = ropeRepository.save(rope);

        // give rope to player (inventory)
        List<Rope> inv = new ArrayList<>();
        inv.add(savedRope);
        p1.setRopesInventory(inv);
        p1 = playerRepository.save(p1);

        final Hold target = new Hold();
        target.setName("target_hold_20"); // <-- added name
        target.setPosition_x(0.0);
        target.setPosition_y(20.0); // distance 20
        target.setIsThereAPlayer(false);
        target.setHoldColor(Color.GREEN);
        final Hold savedTarget = holdRepository.save(target);

        when(userService.findCurrentUser()).thenReturn(savedU1);

        Player out = matchService.movePlayerToHold(savedM.getCode(), savedU1.getUsername(), savedTarget.getId());

        // reload
        Player reloaded = playerRepository.findById(p1.getId()).orElseThrow();
        Gameboard reloadedGb = gameboardRepository.findById(gb.getId()).orElseThrow();

        assertThat(reloaded.getCurrentHold()).isNotNull();
        assertThat(reloaded.getCurrentHold().getId()).isEqualTo(savedTarget.getId());
        // rope should have been removed from player's inventory and added to gameboard
        assertThat(reloaded.getRopesInventory()).noneMatch(r -> r.getId().equals(savedRope.getId()));
        assertThat(reloadedGb.getRopes()).anyMatch(r -> r.getId().equals(savedRope.getId()));
        assertThat(reloaded.getClimbsThisTurn()).isZero();
        assertThat(savedM.getCurrentTurnPlayer().getId()).isEqualTo(p2.getId());
    }

    @Test
    void movePlayerToHold_withRope_fall_setsPreparing_and_returnsRopeToGameboard_fixedLength() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User u1 = new User();
        u1.setUsername("mover6_fix");
        u1.setPassword("pwd");
        u1.setAuthority(auth);
        final User savedU1 = userRepository.save(u1);

        User other = new User();
        other.setUsername("otherPlayer_fix");
        other.setPassword("pwd");
        other.setAuthority(auth);
        final User savedOther = userRepository.save(other);

        Gameboard gb = new Gameboard();
        gb.setRopes(new ArrayList<>());
        gb = gameboardRepository.save(gb);

        final Match m = new Match();
        m.setName("moveMatch4_fix");
        m.setCode("MOVE04F");
        m.setStatusGame(StatusGame.IN_PROGRESS);
        m.setGameboard(gb);
        m.setPlayers(new ArrayList<>());
        final Match savedM = matchRepository.save(m);

        Player p1 = new Player();
        p1.setUser(savedU1);
        p1.setUsername(savedU1.getUsername());
        p1.setMatch(savedM);
        p1.setPlayerState(PlayerActions.CLIMBING);
        p1.setRopesInventory(new ArrayList<>());
        p1.setStartLineCrossed(true);
        p1.setTotalErrors(0);
        final Hold currentHoldP1 = new Hold();
        currentHoldP1.setName("current_p1_fix");
        currentHoldP1.setPosition_x(0.0);
        currentHoldP1.setPosition_y(5.0);
        currentHoldP1.setIsThereAPlayer(true);
        currentHoldP1.setHoldColor(Color.RED);
        final Hold savedCurrentHoldP1 = holdRepository.save(currentHoldP1);
        p1.setCurrentHold(savedCurrentHoldP1);
        p1 = playerRepository.save(p1);

        Player p2 = new Player();
        p2.setUser(savedOther);
        p2.setUsername(savedOther.getUsername());
        p2.setMatch(savedM);
        p2.setPlayerState(PlayerActions.WAITING);
        final Hold otherHold = new Hold();
        otherHold.setName("other_hold_high_fix");
        otherHold.setPosition_x(0.0);
        otherHold.setPosition_y(30.0);
        otherHold.setIsThereAPlayer(true);
        otherHold.setHoldColor(Color.RED);
        final Hold savedOtherHold = holdRepository.save(otherHold);
        p2.setCurrentHold(savedOtherHold);
        p2 = playerRepository.save(p2);

        savedM.getPlayers().add(p1);
        savedM.getPlayers().add(p2);
        savedM.setCurrentTurnPlayer(p1);
        matchRepository.save(savedM);

        // rope must respect validation min length 10.0 but still be too short for the far hold (distance > 10)
        final Rope shortRope = new Rope();
        shortRope.setName("shorty_fix");
        shortRope.setLength(10.0); // meets validation, still shorter than required distance (~45)
        shortRope.setNumberCarabiners(0);
        shortRope.setRopeColor(Color.RED);
        shortRope.setGameboard(gb);
        final Rope savedShortRope = ropeRepository.save(shortRope);

        List<Rope> inv = new ArrayList<>();
        inv.add(savedShortRope);
        p1.setRopesInventory(inv);
        p1 = playerRepository.save(p1);

        final Hold far = new Hold();
        far.setName("far_hold_50_fix");
        far.setPosition_x(0.0);
        far.setPosition_y(50.0);
        far.setIsThereAPlayer(false);
        far.setHoldColor(Color.RED);
        final Hold savedFar = holdRepository.save(far);

        when(userService.findCurrentUser()).thenReturn(savedU1);

        assertThatThrownBy(() -> matchService.movePlayerToHold(savedM.getCode(), savedU1.getUsername(), savedFar.getId()))
            .isInstanceOf(IllegalStateException.class)
            .hasMessageContaining("You fell! Your rope was too short");

        Player reloaded = playerRepository.findById(p1.getId()).orElseThrow();
        Gameboard reloadedGb = gameboardRepository.findById(gb.getId()).orElseThrow();

        assertThat(reloaded.getPlayerState()).isEqualTo(PlayerActions.PREPARING);
        assertThat(reloadedGb.getRopes()).anyMatch(r -> r.getId().equals(savedShortRope.getId()));
    }
    

    // STICK
    @Test
    void stick_success_activatesFinalRound_and_changesTurn_fixedStage() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User u1 = new User();
        u1.setUsername("sticker_fixed1");
        u1.setPassword("pwd");
        u1.setAuthority(auth);
        final User savedU1 = userRepository.save(u1);

        User u2 = new User();
        u2.setUsername("nextplayer_fixed");
        u2.setPassword("pwd");
        u2.setAuthority(auth);
        final User savedU2 = userRepository.save(u2);

        Gameboard gb = new Gameboard();
        gb.setRopes(new ArrayList<>());
        gb = gameboardRepository.save(gb);

        Match m = new Match();
        m.setName("stickMatchFixed");
        m.setCode("STKFIX01");
        m.setStatusGame(StatusGame.IN_PROGRESS);
        m.setGameboard(gb);
        m.setPlayers(new ArrayList<>());
        final Match savedM = matchRepository.save(m);

        // Stage must have name and holds to satisfy bean validation
        Stage stage3 = new Stage();
        stage3.setLevel(3);
        stage3.setName("stage_lvl3_fixed");
        stage3.setHolds(new ArrayList<>());
        final Stage savedStage3 = stageRepository.save(stage3);

        Hold level3Hold = new Hold();
        level3Hold.setName("lvl3_fixed_hold");
        level3Hold.setStage(savedStage3);
        level3Hold.setPosition_x(0.0);
        level3Hold.setPosition_y(150.0);
        level3Hold.setIsThereAPlayer(true);
        level3Hold.setHoldColor(Color.RED);
        final Hold savedLevel3Hold = holdRepository.save(level3Hold);

        Player p1 = new Player();
        p1.setUser(savedU1);
        p1.setUsername(savedU1.getUsername());
        p1.setMatch(savedM);
        p1.setPlayerState(PlayerActions.ACTIVE);
        p1.setRopesInventory(new ArrayList<>());
        p1.setSticked(false);
        p1.setCurrentHold(savedLevel3Hold);
        p1.setNumberTurns(0);
        p1 = playerRepository.save(p1);

        Player p2 = new Player();
        p2.setUser(savedU2);
        p2.setUsername(savedU2.getUsername());
        p2.setMatch(savedM);
        p2.setPlayerState(PlayerActions.WAITING);
        p2.setRopesInventory(new ArrayList<>());
        p2.setHasTakenRopeThisTurn(false);
        p2.setNumberTurns(0);
        p2 = playerRepository.save(p2);

        savedM.getPlayers().add(p1);
        savedM.getPlayers().add(p2);
        savedM.setCurrentTurnPlayer(p1);
        matchRepository.save(savedM);

        when(userService.findCurrentUser()).thenReturn(savedU1);

        Match out = matchService.stick(savedM.getCode());

        Player reP1 = playerRepository.findById(p1.getId()).orElseThrow();
        Player reP2 = playerRepository.findById(p2.getId()).orElseThrow();
        Match reM = matchRepository.findById(savedM.getId()).orElseThrow();

        assertThat(reP1.isSticked()).isTrue();
        assertThat(reM.getIsFinalRound()).isTrue();
        assertThat(reP1.getPlayerState()).isEqualTo(PlayerActions.WAITING);
        assertThat(reP2.getPlayerState()).isEqualTo(PlayerActions.ACTIVE);
        assertThat(reM.getCurrentTurnPlayer().getId()).isEqualTo(reP2.getId());
        assertThat(out.getId()).isEqualTo(reM.getId());
    }

    // Fixed version of finish test: ensure Stage valid before saving
    @Test
    void stick_triggers_finish_and_setsWinners_fixedStage() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User u1 = new User();
        u1.setUsername("finisher_fixed1");
        u1.setPassword("pwd");
        u1.setAuthority(auth);
        final User savedU1 = userRepository.save(u1);

        User u2 = new User();
        u2.setUsername("finisher_fixed2");
        u2.setPassword("pwd");
        u2.setAuthority(auth);
        final User savedU2 = userRepository.save(u2);

        Gameboard gb = new Gameboard();
        gb.setRopes(new ArrayList<>());
        gb = gameboardRepository.save(gb);

        Match m = new Match();
        m.setName("finishMatchFixed");
        m.setCode("FINFIX01");
        m.setStatusGame(StatusGame.IN_PROGRESS);
        m.setGameboard(gb);
        m.setPlayers(new ArrayList<>());
        final Match savedM = matchRepository.save(m);

        Stage stage3 = new Stage();
        stage3.setLevel(3);
        stage3.setName("stage3_fixed_finish");
        stage3.setHolds(new ArrayList<>());
        final Stage savedStage3 = stageRepository.save(stage3);

        Hold holdA = new Hold();
        holdA.setName("holdA_fixed");
        holdA.setPosition_x(0.0);
        holdA.setPosition_y(150.0);
        holdA.setIsThereAPlayer(true);
        holdA.setHoldColor(Color.RED);
        holdA.setStage(savedStage3);
        final Hold savedHoldA = holdRepository.save(holdA);

        Hold holdB = new Hold();
        holdB.setName("holdB_fixed");
        holdB.setPosition_x(0.0);
        holdB.setPosition_y(150.0);
        holdB.setIsThereAPlayer(true);
        holdB.setHoldColor(Color.RED);
        holdB.setStage(savedStage3);
        final Hold savedHoldB = holdRepository.save(holdB);

        Player p1 = new Player();
        p1.setUser(savedU1);
        p1.setUsername(savedU1.getUsername());
        p1.setMatch(savedM);
        p1.setPlayerState(PlayerActions.ACTIVE);
        p1.setSticked(false);
        p1.setNumberTurns(0);
        p1.setCurrentHold(savedHoldA);
        p1 = playerRepository.save(p1);

        Player p2 = new Player();
        p2.setUser(savedU2);
        p2.setUsername(savedU2.getUsername());
        p2.setMatch(savedM);
        p2.setPlayerState(PlayerActions.WAITING);
        p2.setSticked(false);
        p2.setNumberTurns(1); // already 1 so finishing condition meets
        p2.setCurrentHold(savedHoldB);
        p2 = playerRepository.save(p2);

        savedM.getPlayers().add(p1);
        savedM.getPlayers().add(p2);
        savedM.setCurrentTurnPlayer(p1);
        matchRepository.save(savedM);

        when(userService.findCurrentUser()).thenReturn(savedU1);

        Match out = matchService.stick(savedM.getCode());

        Match reM = matchRepository.findById(savedM.getId()).orElseThrow();

        assertThat(reM.getStatusGame()).isEqualTo(es.us.dp1.lx_xy_24_25.Rocodromo.enums.StatusGame.FINISHED);
        assertThat(reM.getWinners()).isNotEmpty();
        assertThat(reM.getWinners()).contains(savedU1.getUsername(), savedU2.getUsername());
    }


    @Test
    void stick_throws_when_not_authenticated_user_on_turn() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User u1 = new User();
        u1.setUsername("sticker2");
        u1.setPassword("pwd");
        u1.setAuthority(auth);
        final User savedU1 = userRepository.save(u1);

        User other = new User();
        other.setUsername("not_the_turn_user");
        other.setPassword("pwd");
        other.setAuthority(auth);
        final User savedOther = userRepository.save(other);

        Gameboard gb = new Gameboard();
        gb.setRopes(new ArrayList<>());
        gb = gameboardRepository.save(gb);

        Match m = new Match();
        m.setName("stickMatch2");
        m.setCode("STICK02");
        m.setStatusGame(StatusGame.IN_PROGRESS);
        m.setGameboard(gb);
        m.setPlayers(new ArrayList<>());
        final Match savedM = matchRepository.save(m);

        Player p1 = new Player();
        p1.setUser(savedU1);
        p1.setUsername(savedU1.getUsername());
        p1.setMatch(savedM);
        p1.setPlayerState(PlayerActions.ACTIVE);
        p1.setSticked(false);
        p1.setNumberTurns(0);
        p1 = playerRepository.save(p1);

        savedM.getPlayers().add(p1);
        savedM.setCurrentTurnPlayer(p1);
        matchRepository.save(savedM);

        // userService returns a different user
        when(userService.findCurrentUser()).thenReturn(savedOther);

        assertThatThrownBy(() -> matchService.stick(savedM.getCode()))
            .isInstanceOf(IllegalStateException.class)
            .hasMessageContaining("You can only stick during your turn.");
    }

    @Test
    void stick_throws_when_player_not_on_level3() {
        Authorities auth = new Authorities();
        auth.setAuthority("PLAYER");
        auth = authoritiesRepository.save(auth);

        User u = new User();
        u.setUsername("sticker3");
        u.setPassword("pwd");
        u.setAuthority(auth);
        final User savedU = userRepository.save(u);

        Gameboard gb = new Gameboard();
        gb.setRopes(new ArrayList<>());
        gb = gameboardRepository.save(gb);

        Match m = new Match();
        m.setName("stickMatch3");
        m.setCode("STICK03");
        m.setStatusGame(StatusGame.IN_PROGRESS);
        m.setGameboard(gb);
        m.setPlayers(new ArrayList<>());
        final Match savedM = matchRepository.save(m);

        Player p = new Player();
        p.setUser(savedU);
        p.setUsername(savedU.getUsername());
        p.setMatch(savedM);
        p.setPlayerState(PlayerActions.ACTIVE);
        p.setSticked(false);
        p.setNumberTurns(0);
        p = playerRepository.save(p);

        savedM.getPlayers().add(p);
        savedM.setCurrentTurnPlayer(p);
        matchRepository.save(savedM);

        when(userService.findCurrentUser()).thenReturn(savedU);

        assertThatThrownBy(() -> matchService.stick(savedM.getCode()))
            .isInstanceOf(IllegalStateException.class)
            .hasMessageContaining("You can only stick when you are on a level 3 hold.");
    }

    private Match createClimbingMatch(String code, int inventorySize) {
        Authorities authority = new Authorities();
        authority.setAuthority("PLAYER");
        authority = authoritiesRepository.save(authority);

        Gameboard gameboard = new Gameboard();
        gameboard.setRopes(new ArrayList<>());
        gameboard = gameboardRepository.save(gameboard);

        Match match = new Match();
        match.setName(code);
        match.setCode(code);
        match.setStatusGame(StatusGame.IN_PROGRESS);
        match.setGameboard(gameboard);
        match.setPlayers(new ArrayList<>());
        match = matchRepository.save(match);

        Player current = createPlayer(match, authority, code + "-active", PlayerActions.ACTIVE);
        Player next = createPlayer(match, authority, code + "-waiting", PlayerActions.WAITING);
        for (int index = 0; index < inventorySize; index++) {
            current.getRopesInventory().add(createRope(gameboard, 30.0 + index, 0));
        }
        match.getPlayers().add(current);
        match.getPlayers().add(next);
        match.setCurrentTurnPlayer(current);
        when(userService.findCurrentUser()).thenReturn(current.getUser());
        return matchRepository.save(match);
    }

    private Player createPlayer(Match match, Authorities authority, String username, PlayerActions state) {
        User user = new User();
        user.setUsername(username);
        user.setPassword("pwd");
        user.setAuthority(authority);
        user = userRepository.save(user);

        Player player = new Player();
        player.setUser(user);
        player.setUsername(username);
        player.setMatch(match);
        player.setPlayerState(state);
        player.setNumberTurns(0);
        player.setTotalErrors(0);
        player.setNumberCarabiners(2);
        player.setRopesInventory(new ArrayList<>());
        return playerRepository.save(player);
    }

    private Rope createRope(Gameboard gameboard, double length, int carabiners) {
        Rope rope = new Rope();
        rope.setName("green-" + length);
        rope.setRopeColor(Color.GREEN);
        rope.setLength(length);
        rope.setNumberCarabiners(carabiners);
        rope.setGameboard(gameboard);
        return ropeRepository.save(rope);
    }

    private Hold createHold(String name, double height, Color color) {
        Hold hold = new Hold();
        hold.setName(name);
        hold.setPosition_x(0.0);
        hold.setPosition_y(height);
        hold.setHoldColor(color);
        hold.setIsThereAPlayer(false);
        return holdRepository.save(hold);
    }





}
