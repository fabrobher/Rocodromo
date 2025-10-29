package es.us.dp1.lx_xy_24_25.Rocodromo.matches;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.MatchType;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.StatusGame;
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

    @Transactional
    public void deleteById(Integer id) {
        matchRepository.findById(id).ifPresent(matchRepository::delete);
    }

     @Transactional
    public void deleteMatch(Integer id) {
        Match match = matchRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Match not found"));

        // Si hay jugadores, bórralos primero
        if (!match.getPlayers().isEmpty()) {
            playerRepository.deleteAllByMatchId(id);
        }

        matchRepository.delete(match);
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
            current.setNumberTurns((current.getNumberTurns() == null ? 0 : current.getNumberTurns()) + 1);
            current.setTotalErrors(0);
            playerRepository.save(current);
        }

        nextPlayer.setPlayerState(PlayerActions.ACTIVE); // NextPlayer a Active
        nextPlayer.setHasTakenRopeThisTurn(false);
        playerRepository.save(nextPlayer);

        match.setCurrentTurnPlayer(nextPlayer);

        // Comprobar si la partida debe finalizar
        if (match.shouldFinishNow(players)) {
            finishMatchByHeight(match, players);
        }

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

    



    // MOVIMIENTO PRINCIPAL DEL JUGADOR-------------------------------------------------
    @Transactional(noRollbackFor = IllegalStateException.class)
    public Player movePlayerToHold(String matchCode, String username, Integer holdId) {
        // --- 1. Buscar la partida ---
        Match match = getMatchByCode(matchCode);
        if (match == null)
            throw new IllegalStateException("Match not found");

        // --- 2. Obtener el tablero ---
        Gameboard gameboard = match.getGameboard();
        if (gameboard == null)
            throw new IllegalStateException("No gameboard associated with this match");

        // --- 3. Buscar al jugador actual ---
        Player currentPlayer = match.getPlayers().stream()
            .filter(p -> p.getUser().getUsername().equals(username))
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("Player not found in match"));

        // --- 4. Verificar turno ---
        if (!match.getCurrentTurnPlayer().getId().equals(currentPlayer.getId())) {
            throw new IllegalStateException("It's not your turn!");
        }

        // --- 5. Verificar estado ---
        if (currentPlayer.getPlayerState() != PlayerActions.CLIMBING) {
            throw new IllegalStateException("You must be in CLIMBING state to move.");
        }

        // --- 6. Obtener el hold destino ---
        Hold targetHold = holdRepository.findById(holdId)
            .orElseThrow(() -> new IllegalStateException("Hold not found"));

        // Verificar si el hold está ocupado
        if (Boolean.TRUE.equals(targetHold.getIsThereAPlayer())) {
            throw new IllegalStateException("Target hold is already occupied!");
        }

        // --- 7. Movimiento libre si aún no ha cruzado la línea de salida ---
        if (!currentPlayer.isStartLineCrossed()) {
            

            // Si intenta moverse por encima del nivel permitido (altura > 15.0)
            if (targetHold.getPosition_y() > 15.0) {
                throw new IllegalStateException(
                    "First climb is limited to holds at or below 15 meters. Choose a lower hold."
                );
            }
                    
            System.out.println(" Player can move freely to the holds of the first level.");

            // Puede moverse libremente en el primer nivel (altura <= 15.0)
            if (targetHold.getPosition_y() <= 15.0) {
                updateHoldPosition(currentPlayer, targetHold);
                currentPlayer.setStartLineCrossed(true);
                changeTurn(match);

                playerRepository.save(currentPlayer);
                holdRepository.save(targetHold);
                matchRepository.save(match);
            }

            return currentPlayer;
        }

        // --- 8. Si ya cruzó la línea de inicio, debe usar una cuerda ---
        Rope usedRope = currentPlayer.getRopesInventory().stream()
            .filter(r -> r.getRopeColor() == targetHold.getHoldColor())
            .max(Comparator.comparingDouble(Rope::getLength))
            .orElseGet(() -> {
                // Incrementar contador de errores
                Integer currentFails = currentPlayer.getTotalErrors() + 1;
                currentPlayer.setTotalErrors(currentFails);
                playerRepository.save(currentPlayer);

                // Si llega a 3 o más → cambio de turno
                if (currentFails >= 3) {
                    changeTurn(match);
                    matchRepository.save(match);
                    throw new IllegalStateException(
                        "You failed 3 times in a row. Your turn ends!"
                    );
                }

                // Si aún no llega a 3, simplemente lanza el error normal
                throw new IllegalStateException(
                    "You don't have any rope of color " + targetHold.getHoldColor() +
                    " (" + currentFails + "/3 failed attempts)"
                );
            });


        // --- 9. Calcular distancia entre holds ---
        double distance = calculateDistance(currentPlayer.getCurrentHold(), targetHold);

        // --- 10. Verificar caída ---
        String fallMessage = checkFallAndHandle(currentPlayer, gameboard, match, usedRope, distance);

        if (fallMessage != null) {
            throw new IllegalStateException(fallMessage);
        }

        // --- 11. Movimiento válido ---
        updateHoldPosition(currentPlayer, targetHold);

        // Devuelve la cuerda usada al banco
        currentPlayer.getRopesInventory().remove(usedRope);
        gameboard.getRopes().add(usedRope);

        // Guardar cambios
        holdRepository.save(targetHold);
        playerRepository.save(currentPlayer);
        gameboardRepository.save(gameboard);
        matchRepository.save(match);

        // --- 12. Cambio de turno ---
        changeTurn(match);
        matchRepository.save(match);

        return currentPlayer;
    }




    private double calculateDistance(Hold currentHold, Hold targetHold) {
        if (currentHold == null) {
            // Desde el suelo
            return targetHold.getPosition_y();
        }

        double dx = targetHold.getPosition_x() - currentHold.getPosition_x();
        double dy = targetHold.getPosition_y() - currentHold.getPosition_y();
        return Math.sqrt(dx * dx + dy * dy);
    }



    private void updateHoldPosition(Player player, Hold targetHold) {
        Hold previousHold = player.getCurrentHold();
        if (previousHold != null) {
            previousHold.setIsThereAPlayer(false);
            previousHold.setOccupiedBy(null);
            holdRepository.save(previousHold);
        }

        targetHold.setIsThereAPlayer(true);
        targetHold.setOccupiedBy(player);
        player.setCurrentHold(targetHold);
    }


    @Transactional(noRollbackFor = IllegalStateException.class)
    public String checkFallAndHandle(Player currentPlayer, Gameboard gameboard, Match match, Rope usedRope, double distance) {
        // --- No hay caídas si está aún en la línea de salida ---
        if (!currentPlayer.isStartLineCrossed()) {
            return null;
        }

        // --- Si la cuerda no llega ---
        if (distance > usedRope.getLength()) {
            // Devuelve la cuerda al banco
            currentPlayer.getRopesInventory().remove(usedRope);
            gameboard.getRopes().add(usedRope);

            // Determinar si es el jugador más alto
            boolean isHighest = match.getPlayers().stream()
                .allMatch(p -> p.getCurrentHold() == null ||
                    (p.getCurrentHold().getPosition_y() <= 
                        (currentPlayer.getCurrentHold() != null ? currentPlayer.getCurrentHold().getPosition_y() : 0)));

            if (!isHighest) {
                // --- Jugador NO es el más alto ---
                currentPlayer.setPlayerState(PlayerActions.PREPARING);
                playerRepository.save(currentPlayer);
                gameboardRepository.save(gameboard);
                matchRepository.save(match);

                return "You fell! Your rope was too short, Total distance: (" + distance + "). You are now in PREPARING state and can take a new rope.";
            } else {
                // --- Jugador ES el más alto ---
                changeTurn(match);
                matchRepository.save(match);

                return "You fell! Your rope was too short, Total distance: (" + distance + "). Your turn has ended.";
            }
        }

        return null; // Sin caída
    }



    // PLANTARSE Y TERMINAR PARTIDA-------------------------------------------------------------

    @Transactional
    public Match stick(String matchCode) {
        Match match = getMatchByCode(matchCode);
        if (match == null)
            throw new IllegalStateException("Match not found.");

        Player current = match.getCurrentTurnPlayer();
        if (current == null)
            throw new IllegalStateException("No player is currently on turn.");

        User user = userService.findCurrentUser();
        if (user == null)
            throw new IllegalStateException("No authenticated user found.");

        if (!current.getUser().getUsername().equals(user.getUsername())) {
            throw new IllegalStateException("You can only stick during your turn.");
        }

        if (Boolean.TRUE.equals(current.isSticked())) {
            throw new IllegalStateException("You have already stuck previously.");
        }

        if (Boolean.TRUE.equals(match.getIsFinalRound())) {
            throw new IllegalStateException("It is the final turn, you cannot stick again.");
        }

        if (!current.isOnLevel3()) {
            throw new IllegalStateException("You can only stick when you are on a level 3 hold.");
        }

        //  Al plantarse, se suma un turno
        current.setNumberTurns((current.getNumberTurns() == null ? 0 : current.getNumberTurns()) + 1);
        current.setSticked(true);
        playerRepository.save(current);

        //  Si es el primero en plantarse, activa la ronda final
        if (!Boolean.TRUE.equals(match.getIsFinalRound())) {
            match.setFinalRound(true);
            match.setTurnsToEnd(current.getNumberTurns());
        }

        //  Cambio de turno inmediato
        List<Player> players = match.getPlayers();
        Player nextPlayer = getNextPlayer(match, players, current);

        if (nextPlayer != null) {
            current.setPlayerState(PlayerActions.WAITING);
            nextPlayer.setPlayerState(PlayerActions.ACTIVE);
            nextPlayer.setHasTakenRopeThisTurn(false);
            match.setCurrentTurnPlayer(nextPlayer);
            playerRepository.save(current);
            playerRepository.save(nextPlayer);
        }

        matchRepository.save(match);

        //  Verificar si ya todos alcanzaron el turno del jugador que se plantó
        if (match.shouldFinishNow(players)) {
            finishMatchByHeight(match, players);
        }

        

        // Guarda y devuelve el match actualizado
        return matchRepository.save(match);
    }


    private Player getNextPlayer(Match match, List<Player> players, Player current) {
        if (players == null || players.isEmpty()) return null;
        int currentIndex = players.indexOf(current);
        int nextIndex = (currentIndex + 1) % players.size();
        return players.get(nextIndex);
    }





    // Finalizar la partida por altura
    private void finishMatchByHeight(Match match, List<Player> players) {
        if (players == null || players.isEmpty()) throw new IllegalStateException("No hay jugadores para determinar el ganador.");

        // Mejor nivel alcanzado
        int bestLevel = players.stream()
            .mapToInt(p -> {
                Hold h = p.getCurrentHold();
                return (h == null || h.getStage() == null) ? Integer.MIN_VALUE : h.getStage().getLevel();
            })
            .max().orElse(Integer.MIN_VALUE);

        // Mejor posición_y entre los que están en bestLevel
        double bestY = players.stream()
            .filter(p -> {
                Hold h = p.getCurrentHold();
                int lvl = (h == null || h.getStage() == null) ? Integer.MIN_VALUE : h.getStage().getLevel();
                return lvl == bestLevel;
            })
            .mapToDouble(p -> {
                Hold h = p.getCurrentHold();
                return (h == null) ? Double.NEGATIVE_INFINITY : h.getPosition_y();
            })
            .max().orElse(Double.NEGATIVE_INFINITY);

        // Todos los ganadores (empate posible)
        List<Player> winners = players.stream()
            .filter(p -> {
                Hold h = p.getCurrentHold();
                int lvl = (h == null || h.getStage() == null) ? Integer.MIN_VALUE : h.getStage().getLevel();
                double y = (h == null) ? Double.NEGATIVE_INFINITY : h.getPosition_y();
                return lvl == bestLevel && Double.compare(y, bestY) == 0;
            })
            .toList();

        List<String> winnerNames = winners.stream()
        .map(p -> p.getUser()!=null ? p.getUser().getUsername() : (p.getUsername()!=null ? p.getUsername() : "unknown"))
        .toList();


        // Aquí puedes registrar los winners en `match` si tienes campo (ej. match.setWinners(winners))
        // Por ahora solo finalizamos la partida
        match.setWinners(new ArrayList<>(winnerNames)); 
        match.setStatusGame(StatusGame.FINISHED);
        match.setEndDate(LocalDateTime.now());
        matchRepository.save(match);
    }






    
}

