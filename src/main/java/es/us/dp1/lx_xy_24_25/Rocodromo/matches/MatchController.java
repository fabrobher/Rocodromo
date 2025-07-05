package es.us.dp1.lx_xy_24_25.Rocodromo.matches;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.GameboardRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.PlayerRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.UserRepository;

@RestController
@RequestMapping("/api/v1/matches")
public class MatchController {
    
    private final MatchRepository matchRepository;

    private final GameboardRepository gameboardRepository;

    private final UserRepository userRepository;

    private final PlayerRepository playerRepository;



    @Autowired
    public MatchController( MatchRepository matchRepository,
            GameboardRepository gameboardRepository,
            UserRepository userRepository, 
            PlayerRepository playerRepository) {
        this.matchRepository = matchRepository;
        this.gameboardRepository = gameboardRepository;
        this.userRepository = userRepository;
        this.playerRepository = playerRepository;
    }

    // 





}
