package es.us.dp1.lx_xy_24_25.Rocodromo.holds;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.lx_xy_24_25.Rocodromo.exceptions.ResourceNotFoundException;

@Service
public class HoldService {

    public HoldRepository holdRepository;

    @Autowired
    public HoldService(HoldRepository holdRepository){
        this.holdRepository = holdRepository;
    }

    // GETS--------------------------------------------------------------------------------
    @Transactional(readOnly = true)
    public Iterable<Hold> getAllHolds()throws DataAccessException{
        return holdRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Hold findHoldById(Integer id)throws DataAccessException{
        Optional<Hold> h = holdRepository.findByHoldId(id);
        return h.isEmpty()?null:h.get();
    }


    @Transactional(readOnly = true)
    public List<HoldDTO> findAllHoldsAsDTO() {
        List<Hold> holds = holdRepository.findAll();
        return HoldMapper.toDTOList(holds);
    }


    // SAVE--------------------------------------------------------------------------------
    @Transactional
    public Hold save(Hold hold) throws DataAccessException {
        holdRepository.save(hold);
        return hold;
    }

    @Transactional
	public Hold updateIsThereAPlayer(Boolean bool, int holdId) throws DataAccessException {
		Hold toUpdate = findHoldById(holdId);
		toUpdate.setIsThereAPlayer(bool);
		return save(toUpdate);
	}

    // FUNCTIONS--------------------------------------------------------------------------------
    @Transactional
    public Double distanceBetweenHold(Integer holdId1, Integer holdId2) throws DataAccessException {

        
        Hold hold1 = findHoldById(holdId1);

        if (hold1 == null) {
            throw new ResourceNotFoundException("Hold", "ID", holdId1);
        }
    
        Hold hold2 = findHoldById(holdId2);

        if (hold2 == null) {
            throw new ResourceNotFoundException("Hold", "ID", holdId2);
        }
        //Obtengo las posiciones de las coordenadas "x" e "y" de los puntos de hold1
        Double xHold1 = hold1.getPosition_x();
        Double yHold1 = hold1.getPosition_y();

        //Obtengo las posiciones de las coordenadas "x" e "y" de los puntos de hold12
        Double xHold2 = hold2.getPosition_x();
        Double yHold2 = hold2.getPosition_y();

        // Calculamos el vector H1H2 
        Double vector_X = xHold2 - xHold1;
        Double vector_Y = yHold2 - yHold1;

        // Hacemos el módulo del vector H1H2 y obtenemos la distancia entre los dos puntos
        Double distance = Math.sqrt(Math.pow(vector_X, 2) + Math.pow(vector_Y, 2));
        
        return distance ;
    }

    


    





}
