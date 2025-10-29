package es.us.dp1.lx_xy_24_25.Rocodromo.match;

import static org.assertj.core.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.Gameboard;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.Match;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.StatusGame;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;

class MatchTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void testSetAndGetFields_Positive() {
        Match match = new Match();

        String code = "ABC123";
        LocalDateTime start = LocalDateTime.now();
        LocalDateTime finish = start.plusHours(1);
        Boolean isPublic = true;
        List<String> winners = new ArrayList<>();
        winners.add("player1");
        List<User> users = new ArrayList<>();
        User creator = new User();
        StatusGame statusGame = StatusGame.IN_PROGRESS;
        Integer turnsToEnd = 3;
        Gameboard gameboard = new Gameboard();
        List<Player> players = new ArrayList<>();
        Player currentPlayer = new Player();

        match.setCode(code);
        match.setStartDate(start);
        match.setEndDate(finish);
        match.setIsPublic(isPublic);
        match.setWinners(winners);
        match.setUsers(users);
        match.setCreator(creator);
        match.setStatusGame(statusGame);
        match.setTurnsToEnd(turnsToEnd);
        match.setGameboard(gameboard);
        match.setPlayers(players);
        match.setCurrentTurnPlayer(currentPlayer);

        assertThat(match.getCode()).isEqualTo(code);
        assertThat(match.getStartDate()).isEqualTo(start);
        assertThat(match.getEndDate()).isEqualTo(finish);
        assertThat(match.getIsPublic()).isEqualTo(isPublic);
        assertThat(match.getWinners()).isEqualTo(winners);
        assertThat(match.getUsers()).isEqualTo(users);
        assertThat(match.getCreator()).isEqualTo(creator);
        assertThat(match.getStatusGame()).isEqualTo(statusGame);
        assertThat(match.getTurnsToEnd()).isEqualTo(turnsToEnd);
        assertThat(match.getGameboard()).isEqualTo(gameboard);
        assertThat(match.getPlayers()).isEqualTo(players);
        assertThat(match.getCurrentTurnPlayer()).isEqualTo(currentPlayer);
    }

    @Test
    void testCode_NotBlank_Negative() {
        Match match = new Match();
        match.setCode(""); // inválido por @NotBlank

        Set<ConstraintViolation<Match>> violations = validator.validate(match);
        assertThat(violations).anyMatch(v -> v.getPropertyPath().toString().equals("code"));
    }

    @Test
    void testShouldFinishNow_Positive() {
        Match match = new Match();
        match.setFinalRound(true);
        match.setTurnsToEnd(2);

        Player p1 = new Player();
        p1.setNumberTurns(2);    // alcanzó target
        p1.setSticked(false);

        Player p2 = new Player();
        p2.setNumberTurns(1);
        p2.setSticked(true);     // plantado

        List<Player> players = new ArrayList<>();
        players.add(p1);
        players.add(p2);

        boolean result = match.shouldFinishNow(players);
        assertThat(result).isTrue();
    }

    @Test
    void testShouldFinishNow_Negative() {
        Match match = new Match();
        match.setFinalRound(true);
        match.setTurnsToEnd(3);

        Player p1 = new Player();
        p1.setNumberTurns(2);
        p1.setSticked(false);

        Player p2 = new Player();
        p2.setNumberTurns(1);
        p2.setSticked(false);

        List<Player> players = new ArrayList<>();
        players.add(p1);
        players.add(p2);

        boolean result = match.shouldFinishNow(players);
        assertThat(result).isFalse();
    }
}
