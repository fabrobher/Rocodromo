package es.us.dp1.lx_xy_24_25.Rocodromo.players;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.LobbyActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.MatchService;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.AuthoritiesService;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.UserService;
import es.us.dp1.lx_xy_24_25.Rocodromo.util.RestPreconditions;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/v1/players")
@SecurityRequirement(name = "bearerAuth")
public class PlayerRestController {

    private final PlayerService  playerService;
    private final AuthoritiesService authService;
    private final MatchService matchService;
    private final UserService userService;

    public PlayerRestController(PlayerService playerService, AuthoritiesService authService,
                MatchService matchService, UserService userService) {
        this.playerService = playerService;
        this.authService = authService;
        this.matchService = matchService;
        this.userService = userService;
    }



    @PutMapping("/{code}/toggleReady")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Player> toggleReadyStatus(@PathVariable String code) {
        // Obtener el jugador autenticado en el match correcto
        Player currentPlayer = playerService.findCurrentPlayer(code);
        RestPreconditions.checkNotNull(currentPlayer, "Player", "username", currentPlayer.getUsername());

        // Cambiar el estado entre READY y NOT_READY
        if (currentPlayer.getLobbyState() == LobbyActions.READY) {
            currentPlayer.setLobbyState(LobbyActions.NOT_READY);
        } else {
            currentPlayer.setLobbyState(LobbyActions.READY);
        }

        // Guardar cambios en el repositorio
        Player updated = playerService.savePlayer(currentPlayer);

        // Retornar el player actualizado con estado HTTP 200 OK
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }


    @PutMapping("/{code}/notReady")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Player> togglePlayerStatusToNotReady(@PathVariable String code) {
        // Obtener el jugador autenticado en el match correcto
        Player currentPlayer = playerService.findCurrentPlayer(code);
        RestPreconditions.checkNotNull(currentPlayer, "Player", "username", currentPlayer.getUsername());

        // Establecer el estado como NOT_READY
        currentPlayer.setLobbyState(LobbyActions.NOT_READY);

        // Guardar los cambios
        Player updatedPlayer = playerService.savePlayer(currentPlayer);

        // Retornar el jugador actualizado con estado HTTP 200 OK
        return new ResponseEntity<>(updatedPlayer, HttpStatus.OK);
    }








    




    
}
