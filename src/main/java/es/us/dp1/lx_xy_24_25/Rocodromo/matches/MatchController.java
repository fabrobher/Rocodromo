package es.us.dp1.lx_xy_24_25.Rocodromo.matches;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.LobbyActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.StatusGame;
import es.us.dp1.lx_xy_24_25.Rocodromo.exceptions.ResourceNotFoundException;
import es.us.dp1.lx_xy_24_25.Rocodromo.exceptions.TooManyPlayersInMatchException;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.Gameboard;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.GameboardDTO;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.GameboardService;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.HoldService;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.builder.ConcreteHoldBuilder;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.PlayerMovedDTO;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.PlayerService;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.builder.ConcretePlayerBuilder;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.UserService;
import es.us.dp1.lx_xy_24_25.Rocodromo.util.RestPreconditions;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/v1/matches")
public class MatchController {
    
    private final MatchService matchService;

    private final GameboardService gameboardService;

    private final UserService userService;

    private final PlayerService playerService;

    private final HoldService holdService;




    @Autowired
    public MatchController( MatchService matchService,
            GameboardService gameboardService,
            UserService userService,
            PlayerService playerService,
            HoldService holdService) {
        this.matchService = matchService;
        this.gameboardService = gameboardService;
        this.userService = userService;
        this.playerService = playerService;
        this.holdService = holdService; 
    }

    // GETS--------------------------------------------------------------------------------
    @GetMapping
    public List<Match> getAllMatches() {
        return matchService.getAllMatches();
    }

    @GetMapping("/{id}")
    public Match getMatch(@PathVariable("id") Integer matchdId ) {
        Optional<Match> match=matchService.getMatchById2(matchdId);
        if(!match.isPresent())
            throw new ResourceNotFoundException("Unable to find match with ID:"+matchdId);
        return match.get();
    }


    @GetMapping("/code/{code}")
    public ResponseEntity<Match> getMatchByCode(@PathVariable("code") String code) {
        Match match = matchService.getMatchByCode(code);
        if (match == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        // Forzar la carga de usuarios si es una relación LAZY
        match.getPlayers().size(); // Esto inicializa la relación si es LAZY
        return ResponseEntity.ok(match);
    }

    // Obtener el Gameboard con Holds (DTO completo para el frontend)
    @GetMapping("/code/{code}/gameboard")
    public ResponseEntity<?> getGameboardByMatchCode(@PathVariable String code) {
        try {
            GameboardDTO gameboard = gameboardService.getGameboardWithHoldsDTO(code);
            return ResponseEntity.ok(gameboard);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }




    @GetMapping("/code/{code}/ropes")
    public ResponseEntity<List<Rope>> getRopesByMatchCode(@PathVariable("code") String code) {
        Gameboard gameboard = matchService.getGameboardByMatchCode(code);
        if (gameboard == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(gameboard.getRopes());
    }


    
    // DELETE -----------------------------------------------------------------------------

    // DELETE by numeric id
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMatchById(@PathVariable("id") Integer id) {
        try {
            matchService.deleteMatch(id);
            return ResponseEntity.noContent().build();

        } catch (IllegalArgumentException e) {
            // El ID no existe
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Match not found with id " + id);

        } catch (DataIntegrityViolationException e) {
            // Hay jugadores asociados al match
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Cannot delete match because it still has players associated.");

        } catch (Exception e) {
            // Otros errores inesperados
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Unexpected error while deleting the match: " + e.getMessage());
        }
    }


    // DELETE by code (string)
    @DeleteMapping("/code/{code}")
    public ResponseEntity<?> deleteMatchByCode(@PathVariable("code") String code) {
        Match match = matchService.getMatchByCode(code);
        if (match == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Match not found");
        }

        try {
            matchService.deleteMatch(match.getId()); // ✅ pasa el ID en lugar del objeto
            return ResponseEntity.noContent().build();
        } catch (DataIntegrityViolationException e) {
            // Por ejemplo, si hay jugadores asociados
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Cannot delete match because there are players linked to it.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Unexpected error while deleting the match: " + e.getMessage());
        }
    }


    // POST--------------------------------------------------------------------------------
    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Match> createMatch(@RequestBody @Valid Match match) {
        
        User user=userService.findCurrentUser();
        if(user==null)
            throw new BadCredentialsException("We could not find the current user");
        
        match= matchService.initializeMatch(user, match.getName(), match.getCode(), match.getIsPublic());

        return new ResponseEntity<>(match, HttpStatus.CREATED);
    }


    // PUT--------------------------------------------------------------------------------

    // EDITAR MATCH

    @PutMapping("/code/{id}/edit")
    public ResponseEntity<Match> editMatch(@PathVariable Integer id, @RequestBody @Valid Match incoming) {
        Optional<Match> opt = matchService.getMatchById2(id);
        if (!opt.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        Match matchToBeUpdated = opt.get();

        // Update only the fields that make sense for your domain and exist on the entity.
        // Use null checks to avoid unintentionally overwriting fields with null.
        if (incoming.getName() != null) {
            matchToBeUpdated.setName(incoming.getName());
        }
        if (incoming.getCode() != null) {
            matchToBeUpdated.setCode(incoming.getCode());
        }
        if (incoming.getIsPublic() != null) {
            matchToBeUpdated.setIsPublic(incoming.getIsPublic());
        }
        if (incoming.getStartDate() != null) {
            matchToBeUpdated.setStartDate(incoming.getStartDate());
        }
        if (incoming.getEndDate() != null) {
            matchToBeUpdated.setEndDate(incoming.getEndDate());
        }
        if (incoming.getStatusGame() != null) {
            matchToBeUpdated.setStatusGame(incoming.getStatusGame());
        }
        if (incoming.getTurnsToEnd() != null) {
            matchToBeUpdated.setTurnsToEnd(incoming.getTurnsToEnd());
        }
        if (incoming.getWinners() != null) {
            matchToBeUpdated.setWinners(incoming.getWinners());
        }
        if (incoming.getCreator() != null) {
            matchToBeUpdated.setCreator(incoming.getCreator());
        }

        Match updatedMatch = matchService.saveMatch(matchToBeUpdated);
        return ResponseEntity.ok(updatedMatch);
    }


    @PutMapping("/start/{code}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<String> startMatch(@PathVariable("code") String code) {
        // Buscar el match por el código
        Match match = matchService.getMatchByCode(code);

        if (match == null) {
            throw new ResourceNotFoundException("Match not found with code: " + code);
        }

        // Cambiar el estado del match a In Progress
        match.setStatusGame(StatusGame.IN_PROGRESS);
        match.setStartDate(LocalDateTime.now()); // Establecer la hora de inicio
        matchService.saveMatch(match); // Guardar los cambios

        return ResponseEntity.ok("Match status updated to PLAYING");
    }
    
    // Añadir jugador a la partida
    @PutMapping("/{code}/addPlayer")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Map<String, Object>> addPlayerToMatch(@PathVariable("code") String code) {
        Match match = matchService.getMatchByCode(code);
        if (match == null) {
            throw new ResourceNotFoundException("Match not found");
        }

        User user = userService.findCurrentUser();
        if (user == null || user.getId() == null) {
            throw new ResourceNotFoundException("User not found or invalid");
        }

        // Verificar si ya está unido
        boolean alreadyJoined = match.getPlayers().stream()
            .anyMatch(p -> p.getUser() != null && p.getUser().getId().equals(user.getId()));
        if (alreadyJoined) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Collections.singletonMap("message", "User is already part of this match"));
        }

        if (match.getPlayers().size() >= 4) {
            throw new TooManyPlayersInMatchException("Too many players in the match");
        }
         
        // Crear y configurar el nuevo Player
        Player newPlayer = new ConcretePlayerBuilder()
                .withUsername(user.getUsername())
                .withMatch(match)
                .withRopesInventory(new ArrayList<>())
                .withNumberCarabiners(2)
                .withNumberTurns(0)
                .withTotalErrors(0)
                .withPlayerState(PlayerActions.WAITING)
                .withLobbyState(LobbyActions.NOT_READY)
                .withCurrentHold(null)
                .withIsStartLineCrossed(false)
                .withSticked(false)
                .withUser(user)
                .withHasTakenRopeThisTurn(false)
                .build();
        Hold holdInicio= new ConcreteHoldBuilder()
                                .withName("START")
                                .withHoldColor(Color.GRAY)
                                .withIsThereAPlayer(true)
                                .withPositionX(0.0)
                                .withPositionY(0.0)
                                .build();

        newPlayer.setCurrentHold(holdInicio);
        holdInicio.setOccupiedBy(newPlayer);
        
        playerService.savePlayer(newPlayer); // Guardar el nuevo jugador
        holdService.save(holdInicio); // Guardar el hold de inicio

        // Relacionar player con el match (ManyToMany)
        match.getPlayers().add(newPlayer);
        
        // Asociar usuario al match si no está ya
        if (!match.getUsers().contains(user)) {
            match.getUsers().add(user);
        }
        
        // Guardar el match (y en cascada el player, si está configurado)
        matchService.saveMatch(match);

        // Preparar respuesta
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Player added to match successfully");
        response.put("usernames", match.getPlayers().stream()
                .map(Player::getUsername)
                .collect(Collectors.toList()));
        response.put("players", match.getPlayers());

        return ResponseEntity.ok(response);
    }



    // Inicializar el turno actual
    @PutMapping("/{code}/initializeTurn")
    public ResponseEntity<Match> initializeFirstTurn(@PathVariable("code") String code) {
        Match match = matchService.getMatchByCode(code);
        RestPreconditions.checkNotNull(match, "Match", "code", code);

        Match updatedMatch = matchService.initializeFirstTurn(match);
        return new ResponseEntity<>(updatedMatch, HttpStatus.OK);
    }


    // Cambio de turno
    @PutMapping("/{code}/changeTurn")
    public ResponseEntity<?> changeTurn(@PathVariable("code") String code) {
        try {
            return ResponseEntity.ok(matchService.endTurn(code));
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Cambio de estado jugador
    @PutMapping("/{code}/setState/{state}")
    public ResponseEntity<?> setPlayerStateInMatch(@PathVariable("code") String matchCode, @PathVariable("state") PlayerActions state) {
        try {
            Player updatedPlayer = matchService.setPlayerStateInMatch(matchCode, state);
            return ResponseEntity.ok(updatedPlayer);
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    // Asignar cuerda mas corta al jugador actual
    @PutMapping("/{code}/assignRope/{color}")
    public ResponseEntity<?> assignShortestRopeToCurrentPlayer(@PathVariable("code") String code, @PathVariable("color") String color) {
        try {
            Rope rope = matchService.assignShortestRopeToCurrentPlayer(code, Color.valueOf(color.toUpperCase()));
            return ResponseEntity.ok(rope);
        } catch (IllegalStateException | ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid color: " + color);
        }
    }

    @PutMapping("/{code}/assignNextRope/{color}")
    public ResponseEntity<?> assignNextShortestRope(
            @PathVariable("code") String code,
            @PathVariable("color") String color) {
        try {
            Rope rope = matchService.assignLongerRopeBasedOnCarabiners(
                    code, Color.valueOf(color.toUpperCase()));
            return ResponseEntity.ok(rope);
        } catch (IllegalStateException | ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid color: " + color);
        }
    }

    // Añadir un mosquetón a la cuerda más corta
    @PutMapping("/{code}/addCarabiner/{color}")
    public ResponseEntity<?> addCarabinerToShortestRope(@PathVariable("code") String code,@PathVariable("color") String color) {
        try {
            Rope updatedRope = matchService.addCarabinerToShortestRope(code, Color.valueOf(color.toUpperCase()));
            return ResponseEntity.ok(updatedRope);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // Eliminar la cuerda más corta del inventario del jugador actual
    @PutMapping("/{code}/deleteRope/{color}")
    public ResponseEntity<?> deleteShortestRopeFromCurrentPlayer(@PathVariable("code") String code, @PathVariable("color") String color) {
        try {
            // Convertimos el string a enum (asegurando mayúsculas)
            Color enumColor = Color.valueOf(color.toUpperCase());

            // Llamada al servicio
            Rope deleted = matchService.deleteShortestRopeFromCurrentPlayer(code, enumColor);
            return ResponseEntity.ok(deleted);

        } catch (IllegalStateException | ResourceNotFoundException e) {
            // Errores esperados: turno incorrecto, sin cuerdas en inventario, etc.
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());

        } catch (IllegalArgumentException e) {
            // Error de color inválido
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid color: " + color);
        }
    }

    // Movimiento del jugador a un hold específico
    @PutMapping("/{code}/move")
    public ResponseEntity<?> movePlayer(@PathVariable("code") String code, @RequestBody PlayerMovedDTO dto) {
        try {
            Player updated = matchService.movePlayerToHold(code, dto.getUsername(), dto.getHoldId());
            return ResponseEntity.ok(updated);
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    // Accion para que se plante el jugador y terminar la partida
    @PutMapping("/{matchCode}/stick")
    public ResponseEntity<?> stick(@PathVariable String matchCode) {
        try {
            Match updatedMatch = matchService.stick(matchCode);
            return ResponseEntity.ok(updatedMatch);

        } catch (IllegalStateException e) {
            // Errores esperables (turno incorrecto, ya plantado, etc.)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));

        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            // Errores inesperados del servidor
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Internal server error while processing stick action."));
        }
    }


















}
