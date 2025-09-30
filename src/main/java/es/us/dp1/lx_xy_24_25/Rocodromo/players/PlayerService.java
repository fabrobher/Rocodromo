package es.us.dp1.lx_xy_24_25.Rocodromo.players;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.lx_xy_24_25.Rocodromo.exceptions.ResourceNotFoundException;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.UserRepository;

@Service
public class PlayerService {

    private PlayerRepository playerRepository;
    private UserRepository userRepository;

    @Autowired
    public PlayerService(PlayerRepository playerRepository, UserRepository userRepository) {
        this.playerRepository = playerRepository;
        this.userRepository = userRepository; 
        
    }


    @Transactional
	public Player savePlayer(Player player) throws DataAccessException {
		playerRepository.save(player);
		return player;
	}


    @Transactional(readOnly = true)
	public Player findPlayer(String username) {
		return playerRepository.findByPlayerName(username)
				.orElseThrow(() -> new ResourceNotFoundException("Player", "username", username));
	}

    @Transactional(readOnly = true)
	public Player findUser(Integer id) {
		return playerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Player", "id", id));
	}


    @Transactional(readOnly = true)
    public Player findCurrentPlayer() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated())
            throw new ResourceNotFoundException("Nobody authenticated!");

        User currentUser = userRepository.findByUsername(auth.getName())
            .orElseThrow(() -> new ResourceNotFoundException("User", "username", auth.getName()));

        return playerRepository.findByUser(currentUser)
            .orElseThrow(() -> new ResourceNotFoundException("Player", "user", currentUser.getUsername()));
    }

    @Transactional(readOnly = true)
    public Player findCurrentPlayer(String matchCode) {
        // Usuario autenticado
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        
        // Buscar al player de ese usuario en ese match
        return playerRepository.findByUsernameAndMatchCode(username, matchCode)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found in match " + matchCode));
    }





    
}
