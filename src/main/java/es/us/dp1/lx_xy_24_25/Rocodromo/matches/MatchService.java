package es.us.dp1.lx_xy_24_25.Rocodromo.matches;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.MatchType;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.exceptions.ResourceNotFoundException;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.Gameboard;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.GameboardRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.HoldRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.builder.MatchBuilderDirector;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.PlayerRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.RopeRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.UserRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.UserService;
import jakarta.validation.Valid;

@Service
public class MatchService {

    private MatchRepository matchRepository;

    private  MatchBuilderDirector builder;


    private GameboardRepository gameboardRepository;

    private UserRepository userRepository;

    private RopeRepository ropeRepository;

    private PlayerRepository playerRepository;

    private UserService userService;

    private HoldRepository holdRepository;

    


    @Autowired
    public MatchService(MatchRepository matchRepository,MatchBuilderDirector builder, GameboardRepository gameboardRepository,UserRepository userRepository,
    RopeRepository ropeRepository, PlayerRepository playerRepository, UserService userService,
                 HoldRepository holdRepository) {
        this.matchRepository = matchRepository;
        this.builder = builder;
        this.gameboardRepository = gameboardRepository;
        this.userRepository = userRepository;
        this.ropeRepository = ropeRepository ;
        this.playerRepository = playerRepository;
        this.userService = userService;
        this.holdRepository = holdRepository;
    }

    // GETS--------------------------------------------------------------------------------
    @Transactional(readOnly = true)
    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Match getMatchById1(Integer id ){
        Optional<Match> match = matchRepository.findMatchById(id);
        return match.isEmpty() ? null: match.get();
    }

     @Transactional(readOnly = true)
    public Optional<Match> getMatchById2(Integer id) {
        return matchRepository.findById(id);
    }

     @Transactional(readOnly = true)
    public Match getMatchByCode(String code) {
        Match m = matchRepository.findByCode(code);
        return m;
    }

    @Transactional(readOnly = true)
    public List<Match> getMatchesByCreator(User creator) {
        return matchRepository.findByCreator(creator);
    }

    @Transactional(readOnly = true)
    public Gameboard getGameboardByMatchCode(String code) {
        Match match = matchRepository.findByCode(code);
        if (match == null) {
            throw new ResourceNotFoundException("Match with code " + code + " not found.");
        }
        Gameboard gameboard = match.getGameboard();
        if (gameboard == null) {
            throw new ResourceNotFoundException("Gameboard for match with code " + code + " not found.");
        }
        return gameboard;
    }


    // SAVE--------------------------------------------------------------------------------
    @Transactional
    public Match saveMatch(Match m)  throws DataAccessException {
        return matchRepository.save(m);
    }

    @Transactional(readOnly = true)
    public Match updateMatch(@Valid Match match, Integer id) {
        Match matchToUpdate = getMatchById1(id);
        BeanUtils.copyProperties(match, matchToUpdate, "id");
        matchRepository.save(matchToUpdate);
        return matchToUpdate;
    }

    // CREATE--------------------------------------------------------------------------------
   @Transactional
    public Match initializeMatch(User user, String name, String code, Boolean isPublic) {
        
        Match result = builder.ofType(MatchType.Standard)
                                    .withCreator(user)
                                    .withName(name)
                                    .withCode(code)
                                    .withPublic(isPublic)
                                    .build();
        result=saveMatch(result);
        return result;
    }

    /* 
    @Transactional
    public Match cloneMatch(Match match, User user) {        
        return initializeMatch(user);
    }
    */




    // DELETE--------------------------------------------------------------------------------
    @Transactional
    public void delete(Integer id) {
        Match matchToDelete = matchRepository.findById(id).orElse(null);
        if (matchToDelete != null) {
            matchRepository.delete(matchToDelete);
        }
    }


    // FUNCTIONS------------------------------------------------------------------------------



    // Establecer el turno inicial
    @Transactional
    public Match initializeFirstTurn(Match match) {
        if (match == null || match.getPlayers() == null || match.getPlayers().isEmpty()) {
            throw new IllegalStateException("La partida no tiene jugadores para asignar el turno.");
        }

        User creator = match.getCreator();
        if (creator == null) {
            throw new IllegalStateException("La partida no tiene un creador definido.");
        }

        // Buscar el Player asociado al creador
        Player creatorPlayer = match.getPlayers().stream()
            .filter(p -> p.getUser().equals(creator))
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("El creador no está entre los jugadores."));

        // Establecer el estado del creador a ACTIVE y asignarlo como turno actual
        creatorPlayer.setPlayerState(PlayerActions.ACTIVE);
        playerRepository.save(creatorPlayer);

        match.setCurrentTurnPlayer(creatorPlayer);
        return matchRepository.save(match);
    }



    // Cambio de turno
    @Transactional
    public Match changeTurn(Match match) {
        List<Player> players = match.getPlayers();
        if (players == null || players.isEmpty()) {
            throw new IllegalStateException("La partida no tiene jugadores para avanzar turno.");
        }

        Player current = match.getCurrentTurnPlayer();
        int currentIndex = players.indexOf(current);

        int nextIndex = (currentIndex + 1) % players.size();
        Player nextPlayer = players.get(nextIndex);

        // Actualizar el estado del jugador saliente y entrante
        if (current != null) {
            current.setPlayerState(PlayerActions.WAITING); //  Current Player a Waiting
            playerRepository.save(current);
        }

        nextPlayer.setPlayerState(PlayerActions.ACTIVE); // NextPlayer a Active
        nextPlayer.setHasTakenRopeThisTurn(false);
        playerRepository.save(nextPlayer);

        match.setCurrentTurnPlayer(nextPlayer);

        return matchRepository.save(match);
    }

        @Transactional
        public Player setPlayerStateInMatch(String matchCode, PlayerActions state) {
            Match match = getMatchByCode(matchCode);
            if (match == null) throw new IllegalStateException("Match not found");

            Player currentTurnPlayer = match.getCurrentTurnPlayer();
            if (currentTurnPlayer == null) {
                throw new IllegalStateException("No current turn player set for this match!");
            }

            User user = userService.findCurrentUser();
            if (!user.getUsername().equals(currentTurnPlayer.getUser().getUsername())) {
                throw new IllegalStateException("You can only change your own state during your turn!");
            }

            //  Solo comprobamos si intenta escalar (CLIMBING)
            if (state == PlayerActions.CLIMBING) {
                // Debe tener al menos una cuerda
                if (currentTurnPlayer.getRopesInventory() == null || currentTurnPlayer.getRopesInventory().isEmpty()) {
                    throw new IllegalStateException("You need at least one rope to start climbing!");
                }
            }

            // Cambiar al estado solicitado
            currentTurnPlayer.setPlayerState(state);
            playerRepository.save(currentTurnPlayer);
            matchRepository.save(match);

            return currentTurnPlayer;
        }

    
    // CUERDAS ------------------------------------------------------------------------------------------------------------------------


    // Asignar la cuerda más corta al jugador actual
    @Transactional
    public Rope assignShortestRopeToCurrentPlayer(String matchCode, Color color) {
        Match match = getMatchByCode(matchCode);

        if (match == null) {
            throw new ResourceNotFoundException("Match with code " + matchCode + " not found.");
        }

        Gameboard gameboard = match.getGameboard();
        List<Rope> ropes = ropeRepository.findAllByColorAndGameboardIdOrdered(color, gameboard.getId());

        if (ropes.isEmpty()) {
            throw new IllegalStateException("No ropes found for the specified color and gameboard.");
        }

        Rope selectedRope = ropes.get(0); // Más corta
        Player currentPlayer = match.getCurrentTurnPlayer();

        if (currentPlayer == null) {
            throw new IllegalStateException("No current turn player set for this match.");
        }
        
        

        User currentUser = userService.findCurrentUser();

        // Verificar que es su turno
        if (!currentUser.getUsername().equals(currentPlayer.getUser().getUsername())) {
            throw new IllegalStateException("It is not your turn.");
        }

        // Verificar que está en estado PREPARING
        if (currentPlayer.getPlayerState() != PlayerActions.PREPARING) {
            throw new IllegalStateException("You are not in PREPARING state. To manage the ropes, you must be in PREPARING state.");
        }

        // Verificar si ya ha cogido una cuerda en este turno
        if (currentPlayer.isHasTakenRopeThisTurn()) {
            throw new IllegalStateException("You can only pick one rope per turn.");
        }

        // Verificar que el jugador no tenga ya 3 cuerdas
        if (currentPlayer.hasFullRopeInventory()) {
            throw new IllegalStateException("The player already has the maximum number of ropes (3).");
        }

        // Sumar mosquetones si la cuerda los tiene
        if(selectedRope.getNumberCarabiners() !=0){
            Integer numberCarabinersPlayer = currentPlayer.getNumberCarabiners();
            currentPlayer.setNumberCarabiners(numberCarabinersPlayer + selectedRope.getNumberCarabiners());
        }

        // La cuerda pasa a no tener mosquetones
        selectedRope.setNumberCarabiners(0);

        // Asignar cuerda al jugador
        currentPlayer.getRopesInventory().add(selectedRope);
        currentPlayer.setHasTakenRopeThisTurn(true);

        // Eliminar cuerda del gameboard
        gameboard.getRopes().remove(selectedRope);

        // Guardar los cambios
        playerRepository.save(currentPlayer);
        gameboardRepository.save(gameboard);
        matchRepository.save(match);


        //  Cambio de turno automático
        changeTurn(match);

        return selectedRope;
    }

    @Transactional
    public Rope assignLongerRopeBasedOnCarabiners(String matchCode, Color color) {
        Match match = getMatchByCode(matchCode);
        if (match == null) throw new IllegalStateException("Match not found");

        Player currentPlayer = match.getCurrentTurnPlayer();
        if (currentPlayer == null) {
            throw new IllegalStateException("No current player");
        }

        // Verificar usuario actual
        User currentUser = userService.findCurrentUser();
        if (!currentUser.getUsername().equals(currentPlayer.getUser().getUsername())) {
            throw new IllegalStateException("It's not your turn");
        }

        // Verificar que está en estado PREPARING
        if (currentPlayer.getPlayerState() != PlayerActions.PREPARING) {
            throw new IllegalStateException("You are not in PREPARING state. To manage the ropes, you must be in PREPARING state.");
        }


        // Obtener todas las cuerdas del tablero de ese color, ordenadas
        Gameboard gameboard = match.getGameboard();
        List<Rope> ropes = ropeRepository.findAllByColorAndGameboardIdOrdered(color, gameboard.getId());

        if (ropes.size() < 2) {
            throw new IllegalStateException("Not enough ropes of this color available");
        }

        Rope ropeFirst = ropes.get(0);
        int carabiners = ropeFirst.getNumberCarabiners();

        if (carabiners == 0) {
            throw new IllegalStateException("The shortest rope has no carabiners");
        }

        // índice de la cuerda a elegir: hasta "carabiners" posiciones más largas
        int targetIndex = Math.min(carabiners, ropes.size() - 1);
        Rope chosen = ropes.get(targetIndex);

        // Asignar cuerda al jugador
        currentPlayer.getRopesInventory().add(chosen);
        currentPlayer.setHasTakenRopeThisTurn(true);

        // Sumar mosquetones si la cuerda los tiene
        if (chosen.getNumberCarabiners() > 0) {
            currentPlayer.setNumberCarabiners(
                currentPlayer.getNumberCarabiners() + chosen.getNumberCarabiners()
            );
        }

        // La cuerda pasa a no tener mosquetones
        chosen.setNumberCarabiners(0);

        // Eliminar cuerda del gameboard
        gameboard.getRopes().remove(chosen);

        // Guardar los cambios
        playerRepository.save(currentPlayer);
        gameboardRepository.save(gameboard);
        matchRepository.save(match);

        // Cambio de turno automático
        changeTurn(match);

        return chosen;
    }


    

    @Transactional
    public Rope addCarabinerToShortestRope(String matchCode, Color color) {
        Match match = getMatchByCode(matchCode);
        if (match == null) throw new IllegalStateException("Match not found");

        Gameboard gameboard = match.getGameboard();
        List<Rope> ropes = ropeRepository.findAllByColorAndGameboardIdOrdered(color, gameboard.getId());
        if (ropes.isEmpty()) throw new IllegalStateException("No ropes of this color");

        Player currentPlayer = match.getCurrentTurnPlayer();
        if (currentPlayer == null) {
            throw new IllegalStateException("No current player");
        }

        // Verificar usuario actual
        User currentUser = userService.findCurrentUser();
        if (!currentUser.getUsername().equals(currentPlayer.getUser().getUsername())) {
            throw new IllegalStateException("It's not your turn");
        }

        // Verificar que está en estado PREPARING
        if (currentPlayer.getPlayerState() != PlayerActions.PREPARING) {
            throw new IllegalStateException("You are not in PREPARING state. To manage the ropes, you must be in PREPARING state.");
        }


        // Verificar mosquetones disponibles
        if (currentPlayer.getNumberCarabiners() <= 0) {
            throw new IllegalStateException("You don't have any carabiners");
        }

        // Cuerda más corta
        Rope rope = ropes.get(0);

        // Límite de mosquetones según cuántas cuerdas queden
        int maxCarabiners = ropes.size() - 1;
        if (rope.getNumberCarabiners() >= maxCarabiners) {
            throw new IllegalStateException("You can't add more carabiners to this rope. Limit reached: " + maxCarabiners);
        }

        // Añadir mosquetón
        rope.setNumberCarabiners(rope.getNumberCarabiners() + 1);

        // Quitar un mosquetón al jugador
        currentPlayer.setNumberCarabiners(currentPlayer.getNumberCarabiners() - 1);

        // Guardar cambios
        ropeRepository.save(rope);
        playerRepository.save(currentPlayer);
        matchRepository.save(match);

        return rope;
    }



    @Transactional
    public Rope deleteShortestRopeFromCurrentPlayer(String matchCode, Color color) {
        Match match = getMatchByCode(matchCode);
        if (match == null) throw new IllegalStateException("Match not found");

        Player currentPlayer = match.getCurrentTurnPlayer();
        if (currentPlayer == null) {
            throw new IllegalStateException("No current player");
        }

        // Verificar usuario actual
        User currentUser = userService.findCurrentUser();
        if (!currentUser.getUsername().equals(currentPlayer.getUser().getUsername())) {
            throw new IllegalStateException("It's not your turn");
        }

        // Verificar que está en estado PREPARING
        if (currentPlayer.getPlayerState() != PlayerActions.PREPARING) {
            throw new IllegalStateException("You are not in PREPARING state. To manage the ropes, you must be in PREPARING state.");
        }


        // Buscar cuerdas de ese color en inventario
        List<Rope> playerRopes = currentPlayer.getRopesInventory().stream()
                .filter(r -> r.getRopeColor().equals(color))  // asegúrate de usar getColor()
                .sorted(Comparator.comparingDouble(Rope::getLength))
                .toList();

        if (playerRopes.isEmpty()) {
            throw new IllegalStateException("No ropes of this color in your inventory!");
        }

        // Seleccionamos la más corta
        Rope shortestRope = playerRopes.get(0);

        // Eliminar del inventario del jugador
        currentPlayer.getRopesInventory().remove(shortestRope);

        // Devolverla al tablero SIEMPRE
        Gameboard gameboard = match.getGameboard();
        gameboard.getRopes().add(shortestRope);

        // Guardar cambios
        playerRepository.save(currentPlayer);
        gameboardRepository.save(gameboard);

        return shortestRope;
    }

    

    
    // MOVIMIENTO ------------------------------------------------------------------------------------------------------------------------
  @Transactional
    public Player movePlayerToHold(String matchCode, String username, Integer holdId) {
        Match match = getMatchByCode(matchCode);
        if (match == null) throw new IllegalStateException("Match not found");

        Gameboard gameboard = match.getGameboard();
        if (gameboard == null) throw new IllegalStateException("No gameboard associated with this match");

        Player currentPlayer = match.getPlayers().stream()
            .filter(p -> p.getUser().getUsername().equals(username))
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("Player not found"));

        // 1. Solo puede moverse si es su turno
        Player turnPlayer = match.getCurrentTurnPlayer();
        if (turnPlayer == null || !turnPlayer.getId().equals(currentPlayer.getId())) {
            throw new IllegalStateException("It's not your turn!");
        }

        // 2. Solo puede escalar si está en CLIMBING
        if (currentPlayer.getPlayerState() != PlayerActions.CLIMBING) {
            throw new IllegalStateException("You must be in CLIMBING state to move.");
        }

        // 3. Obtener el hold destino
        Hold targetHold = holdRepository.findById(holdId)
            .orElseThrow(() -> new IllegalStateException("Hold not found"));

        if (Boolean.TRUE.equals(targetHold.getIsThereAPlayer())) {
            throw new IllegalStateException("Target hold is already occupied!");
        }

        // 4. Buscar la cuerda más larga del color correspondiente
        Rope usedRope = currentPlayer.getRopesInventory().stream()
            .filter(r -> r.getRopeColor() == targetHold.getHoldColor())
            .max(Comparator.comparingDouble(Rope::getLength)) // más larga
            .orElseThrow(() -> new IllegalStateException(
                "You don't have any rope of color " + targetHold.getHoldColor()
            ));

        // 5. Calcular distancia entre holds
        double distance = 0.0;
        if (currentPlayer.getCurrentHold() != null) {
            double dx = targetHold.getPosition_x() - currentPlayer.getCurrentHold().getPosition_x();
            double dy = targetHold.getPosition_y() - currentPlayer.getCurrentHold().getPosition_y();
            distance = Math.sqrt(dx * dx + dy * dy);
        } else {
            distance = targetHold.getPosition_y(); // si empieza desde el suelo
        }

        // 6. Verificar caída
        checkFallAndHandle(currentPlayer, gameboard, match, usedRope, distance);

        // 7. Movimiento válido
        Hold previousHold = currentPlayer.getCurrentHold();
        if (previousHold != null) {
            previousHold.setIsThereAPlayer(false);
            previousHold.setOccupiedBy(null);
            holdRepository.save(previousHold);
        }

        targetHold.setIsThereAPlayer(true);
        targetHold.setOccupiedBy(currentPlayer);
        currentPlayer.setCurrentHold(targetHold);

        // Devuelve la cuerda usada al banco del gameboard
        currentPlayer.getRopesInventory().remove(usedRope);
        gameboard.getRopes().add(usedRope);

        holdRepository.save(targetHold);
        playerRepository.save(currentPlayer);
        gameboardRepository.save(gameboard);

        // 8. Cambio de turno tras éxito
        changeTurn(match);
        matchRepository.save(match);

        return currentPlayer;
    }



    @Transactional
    public void checkFallAndHandle(Player currentPlayer, Gameboard gameboard, Match match, Rope usedRope, double distance) {
        if (distance > usedRope.getLength()) {
            // Si la cuerda no llega --> caída
            currentPlayer.getRopesInventory().remove(usedRope);
            gameboard.getRopes().add(usedRope);  // Devuelve la cuerda al banco

            boolean isHighest = match.getPlayers().stream()
                .allMatch(p -> p.getCurrentHold() == null ||
                    (p.getCurrentHold().getPosition_y() <= (currentPlayer.getCurrentHold() != null
                        ? currentPlayer.getCurrentHold().getPosition_y()
                        : 0)));

            if (!isHighest) {
                // Si no es el más alto → puede coger una cuerda del banco
                // Cambia el estado del jugador a PREPARING
                currentPlayer.setPlayerState(PlayerActions.PREPARING);
                playerRepository.save(currentPlayer);
                gameboardRepository.save(gameboard);
                matchRepository.save(match);

                // Cambia el turno antes de lanzar la excepción
                changeTurn(match);

                throw new IllegalStateException(
                    "You fell! Rope was too short, you are in preparing state, so you can take a new rope."
                );
            } else {
                // Si es el más alto → termina turno
                playerRepository.save(currentPlayer);
                gameboardRepository.save(gameboard);
                matchRepository.save(match);
                changeTurn(match); 

                throw new IllegalStateException(
                    "You fell! Rope was too short and your turn ends."
                );
            }
        }
    }















        
}

