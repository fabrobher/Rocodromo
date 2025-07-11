package es.us.dp1.lx_xy_24_25.Rocodromo.players;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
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



    @PutMapping("/toggleReady")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Player> toggleReadyStatus() {
        // Obtener el jugador autenticado
        Player currentPlayer = playerService.findCurrentPlayer();
        RestPreconditions.checkNotNull(currentPlayer, "Player", "username", currentPlayer.getUsername());

        // Cambiar el estado entre READY y WAITING
        if (currentPlayer.getPlayerState() == PlayerActions.READY) {
            currentPlayer.setPlayerState(PlayerActions.WAITING);
        } else {
            currentPlayer.setPlayerState(PlayerActions.READY);
        }

        Player updated = playerService.savePlayer(currentPlayer);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }


    @PutMapping("/notReady")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Player> togglePlayerStatusToNotReady() {
        // Obtener el jugador autenticado
        Player currentPlayer = playerService.findCurrentPlayer();
        RestPreconditions.checkNotNull(currentPlayer, "Player", "username", currentPlayer.getUsername());

        // Establecer el estado como  NotReady
        currentPlayer.setPlayerState(PlayerActions.NOT_READY);

        // Guardar los cambios
        Player updatedPlayer = playerService.savePlayer(currentPlayer);

        // Retornar el jugador actualizado
        return new ResponseEntity<>(updatedPlayer, HttpStatus.OK);
    }







    




    
}
