package es.us.dp1.lx_xy_24_25.Rocodromo.matches;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.GameboardRepository;

@Service
public class MatchService {

    private MatchRepository matchRepository;

    private GameboardRepository gameboardRepository;


    @Autowired
    public MatchService(MatchRepository matchRepository, GameboardRepository gameboardRepository){
        this.matchRepository = matchRepository;
        this.gameboardRepository = gameboardRepository;
    }


    @Transactional(readOnly = true)
    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Match getMatchById(Integer id ){
        Optional<Match> match = matchRepository.findMatchById(id);
        return match.isEmpty() ? null: match.get();
    }

    @Transactional
    public Match save(Match m) {
        return matchRepository.save(m);
    }
}

