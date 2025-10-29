package es.us.dp1.lx_xy_24_25.Rocodromo.match;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.Gameboard;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.HoldService;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.Match;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.MatchController;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.MatchService;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.PlayerService;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.RopeRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.GameboardService;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.PlayerMovedDTO;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.UserService;

@WebMvcTest(controllers = MatchController.class)
@AutoConfigureMockMvc(addFilters = false)
class MatchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MatchService matchService;

    @MockBean
    private GameboardService gameboardService;

    @MockBean
    private UserService userService;

    @MockBean
    private PlayerService playerService;

    @MockBean
    private HoldService holdService;

    @Test
    void stick_returns_ok_and_match_json() throws Exception {
        String code = "MATCH01";
        Match m = new Match();
        m.setId(42);
        m.setCode(code);
        when(matchService.stick(code)).thenReturn(m);

        mockMvc.perform(put("/api/v1/matches/{matchCode}/stick", code)
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.id").value(42))
            .andExpect(jsonPath("$.code").value(code));
    }

    @Test
    void stick_returns_bad_request_when_illegalstate() throws Exception {
        String code = "MATCH02";
        when(matchService.stick(code)).thenThrow(new IllegalStateException("You can only stick during your turn."));

        mockMvc.perform(put("/api/v1/matches/{matchCode}/stick", code)
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("You can only stick during your turn."));
    }

    @Test
    void getMatchByCode_returns_match_and_players() throws Exception {
        String code = "GET01";
        Match m = new Match();
        m.setId(7);
        m.setCode(code);
        m.setPlayers(new ArrayList<>());
        Player p = new Player();
        p.setUsername("playerX");
        m.getPlayers().add(p);

        when(matchService.getMatchByCode(code)).thenReturn(m);

        mockMvc.perform(get("/api/v1/matches/code/{code}", code))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(7))
            .andExpect(jsonPath("$.players[0].username").value("playerX"));
    }

    @Test
    void getGameboardByMatchCode_returns_404_when_not_found() throws Exception {
        String code = "GB01";
        when(gameboardService.getGameboardWithHoldsDTO(code)).thenThrow(new IllegalStateException("Not found"));
        mockMvc.perform(get("/api/v1/matches/code/{code}/gameboard", code))
            .andExpect(status().isNotFound())
            .andExpect(content().string("Not found"));
    }


    @Test
    void getAllMatches_returns_list() throws Exception {
        Match a = new Match(); a.setId(1); a.setName("A");
        Match b = new Match(); b.setId(2); b.setName("B");
        List<Match> list = new ArrayList<>();
        list.add(a); list.add(b);
        when(matchService.getAllMatches()).thenReturn(list);

        mockMvc.perform(get("/api/v1/matches"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value(1))
            .andExpect(jsonPath("$[1].id").value(2));
    }

    @Test
    void getMatchById_returns_match_or_404() throws Exception {
        Match m = new Match(); m.setId(5); m.setName("five");
        when(matchService.getMatchById2(5)).thenReturn(Optional.of(m));

        mockMvc.perform(get("/api/v1/matches/{id}", 5))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(5));

        when(matchService.getMatchById2(99)).thenReturn(Optional.empty());
        mockMvc.perform(get("/api/v1/matches/{id}", 99))
            .andExpect(status().isNotFound());
    }

    @Test
    void deleteMatchById_behaviour() throws Exception {
        // success
        doNothing().when(matchService).deleteMatch(10);
        mockMvc.perform(delete("/api/v1/matches/{id}", 10))
            .andExpect(status().isNoContent());

        // not found -> IllegalArgumentException
        doNothing().when(matchService).deleteMatch(11);
        when(matchService.getMatchById2(11)).thenReturn(Optional.empty());
        // simulate delete throwing
        org.mockito.Mockito.doThrow(new IllegalArgumentException("no")).when(matchService).deleteMatch(11);
        mockMvc.perform(delete("/api/v1/matches/{id}", 11))
            .andExpect(status().isNotFound());
    }

    @Test
    void deleteMatchByCode_behaviour() throws Exception {
        Match m = new Match(); m.setId(20);
        when(matchService.getMatchByCode("CODEX")).thenReturn(m);
        doNothing().when(matchService).deleteMatch(20);

        mockMvc.perform(delete("/api/v1/matches/code/{code}", "CODEX"))
            .andExpect(status().isNoContent());

        when(matchService.getMatchByCode("NONE")).thenReturn(null);
        mockMvc.perform(delete("/api/v1/matches/code/{code}", "NONE"))
            .andExpect(status().isNotFound());
    }

    @Test
    void createMatch_returns_created() throws Exception {
        User u = new User(); u.setId(1); u.setUsername("creator");
        when(userService.findCurrentUser()).thenReturn(u);

        Match created = new Match(); created.setId(33); created.setName("new"); created.setCode("C1");
        when(matchService.initializeMatch(any(), any(), any(), any())).thenReturn(created);

        String body = "{\"name\":\"new\",\"code\":\"C1\",\"isPublic\":true}";
        mockMvc.perform(post("/api/v1/matches/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(33))
            .andExpect(jsonPath("$.name").value("new"));
    }



    @Test
    void startMatch_sets_status_ok() throws Exception {
        Match m = new Match(); m.setCode("START1");
        when(matchService.getMatchByCode("START1")).thenReturn(m);
        when(matchService.saveMatch(any())).thenReturn(m);

        mockMvc.perform(put("/api/v1/matches/start/{code}", "START1"))
            .andExpect(status().isOk())
            .andExpect(content().string("Match status updated to PLAYING"));
    }

    @Test
    void addPlayerToMatch_success() throws Exception {
        Match m = new Match();
        m.setPlayers(new ArrayList<>());
        m.setUsers(new ArrayList<>());
        when(matchService.getMatchByCode("MADD")).thenReturn(m);
        User u = new User(); u.setId(2); u.setUsername("player1");
        when(userService.findCurrentUser()).thenReturn(u);
        when(matchService.saveMatch(any())).thenReturn(m);

        mockMvc.perform(put("/api/v1/matches/{code}/addPlayer", "MADD"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.usernames[0]").value("player1"));
    }

    @Test
    void initializeAndChangeTurn_endpoints() throws Exception {
        Match m = new Match(); m.setCode("T1");
        when(matchService.getMatchByCode("T1")).thenReturn(m);
        when(matchService.initializeFirstTurn(any())).thenReturn(m);
        when(matchService.changeTurn(any())).thenReturn(m);

        mockMvc.perform(put("/api/v1/matches/{code}/initializeTurn", "T1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.code").value("T1"));

        mockMvc.perform(put("/api/v1/matches/{code}/changeTurn", "T1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.code").value("T1"));
    }

    @Test
    void setPlayerStateInMatch_ok_and_badRequest() throws Exception {
        Player out = new Player(); out.setUsername("uX");
        when(matchService.setPlayerStateInMatch("MC", PlayerActions.PREPARING)).thenReturn(out);

        mockMvc.perform(put("/api/v1/matches/{code}/setState/{state}", "MC", "PREPARING"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.username").value("uX"));

        when(matchService.setPlayerStateInMatch("MC", PlayerActions.CLIMBING))
            .thenThrow(new IllegalStateException("You need a rope"));

        mockMvc.perform(put("/api/v1/matches/{code}/setState/{state}", "MC", "CLIMBING"))
            .andExpect(status().isBadRequest())
            .andExpect(content().string("You need a rope"));
    }

    @Test
    void movePlayer_ok_and_badRequest() throws Exception {
        Player p = new Player(); p.setUsername("movedUser");
        when(matchService.movePlayerToHold("MC", "movedUser", 5)).thenReturn(p);

        String body = "{\"username\":\"movedUser\",\"holdId\":5}";
        mockMvc.perform(put("/api/v1/matches/{code}/move", "MC")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.username").value("movedUser"));

        when(matchService.movePlayerToHold("MC", "movedUser", 99))
            .thenThrow(new IllegalStateException("You fell"));
        String body2 = "{\"username\":\"movedUser\",\"holdId\":99}";
        mockMvc.perform(put("/api/v1/matches/{code}/move", "MC")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body2))
            .andExpect(status().isBadRequest())
            .andExpect(content().string("You fell"));
    }
}