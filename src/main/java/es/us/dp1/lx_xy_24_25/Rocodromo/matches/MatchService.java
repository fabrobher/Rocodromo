package es.us.dp1.lx_xy_24_25.Rocodromo.matches;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.MatchType;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.exceptions.ResourceNotFoundException;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.Gameboard;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.GameboardRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.builder.MatchBuilderDirector;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.PlayerRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.RopeRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.UserRepository;
import jakarta.validation.Valid;

@Service
public class MatchService {

    private MatchRepository matchRepository;

    private  MatchBuilderDirector builder;


    private GameboardRepository gameboardRepository;

    private UserRepository userRepository;

    private RopeRepository ropeRepository;

    private PlayerRepository playerRepository;

    


    @Autowired
    public MatchService(MatchRepository matchRepository,MatchBuilderDirector builder, GameboardRepository gameboardRepository,UserRepository userRepository,
    RopeRepository ropeRepository, PlayerRepository playerRepository) {
        this.matchRepository = matchRepository;
        this.builder = builder;
        this.gameboardRepository = gameboardRepository;
        this.userRepository = userRepository;
        this.ropeRepository = ropeRepository ;
        this.playerRepository = playerRepository;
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
        playerRepository.save(nextPlayer);

        match.setCurrentTurnPlayer(nextPlayer);

        return matchRepository.save(match);
    }




    
}

