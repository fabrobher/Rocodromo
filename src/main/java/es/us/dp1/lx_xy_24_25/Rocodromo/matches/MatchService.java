package es.us.dp1.lx_xy_24_25.Rocodromo.matches;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.MatchType;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.GameboardRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.builder.MatchBuilderDirector;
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

    


    @Autowired
    public MatchService(MatchRepository matchRepository,MatchBuilderDirector builder, GameboardRepository gameboardRepository,UserRepository userRepository,
    RopeRepository ropeRepository) {
        this.matchRepository = matchRepository;
        this.builder = builder;
        this.gameboardRepository = gameboardRepository;
        this.userRepository = userRepository;
        this.ropeRepository = ropeRepository ;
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

    // SAVE--------------------------------------------------------------------------------
    @Transactional
    public Match save(Match m)  throws DataAccessException {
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
        result=save(result);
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
    
}

