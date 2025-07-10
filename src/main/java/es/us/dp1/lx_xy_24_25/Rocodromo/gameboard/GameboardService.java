package es.us.dp1.lx_xy_24_25.Rocodromo.gameboard;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GameboardService {

    public GameboardRepository gameboardRepository;

    @Autowired
    public GameboardService(GameboardRepository gameboardRepository){
        this.gameboardRepository = gameboardRepository;
    }
    
    // GETS--------------------------------------------------------------------------------
    @Transactional(readOnly = true)
    public Gameboard findGameboardById(Integer id)throws DataAccessException{
        Optional<Gameboard> b = gameboardRepository.findGameboardById(id);
        return b.isEmpty()?null:b.get();
    }


    @Transactional
    public Gameboard save(Gameboard gameboard) throws DataAccessException {
        gameboardRepository.save(gameboard);
        return gameboard;
    }

    @Transactional
    public void delete(Integer id) {
        gameboardRepository.deleteById(id);
    }
}
