package es.us.dp1.lx_xy_24_25.Rocodromo.matches;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.GameboardRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.UserRepository;
import jakarta.validation.Valid;

@Service
public class MatchService {

    private MatchRepository matchRepository;

    private GameboardRepository gameboardRepository;

    private UserRepository userRepository;


    @Autowired
    public MatchService(MatchRepository matchRepository, GameboardRepository gameboardRepository,UserRepository userRepository) {
        this.matchRepository = matchRepository;
        this.gameboardRepository = gameboardRepository;
        this.userRepository = userRepository;
    }

    // GETS--------------------------------------------------------------------------------
    @Transactional(readOnly = true)
    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Match getMatchById(Integer id ){
        Optional<Match> match = matchRepository.findMatchById(id);
        return match.isEmpty() ? null: match.get();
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
        Match matchToUpdate = getMatchById(id);
        BeanUtils.copyProperties(match, matchToUpdate, "id");
        matchRepository.save(matchToUpdate);
        return matchToUpdate;
    }

    // DELETE--------------------------------------------------------------------------------
    @Transactional
    public void delete(Integer id) {
        Match matchToDelete = matchRepository.findById(id).orElse(null);
        if (matchToDelete != null) {
            matchRepository.delete(matchToDelete);
        }
    }
    
}

