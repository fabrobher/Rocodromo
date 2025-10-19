package es.us.dp1.lx_xy_24_25.Rocodromo.gameboard;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.HoldMapper;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.RopeRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.sections.SectionMapper;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.StageMapper;
import jakarta.validation.Valid;

@Service
public class GameboardService {

    public GameboardRepository gameboardRepository;

    public RopeRepository ropeRepository;

    @Autowired
    public GameboardService(GameboardRepository gameboardRepository, RopeRepository ropeRepository) {
        this.gameboardRepository = gameboardRepository;
        this.ropeRepository = ropeRepository;
    }
    
    // GETS--------------------------------------------------------------------------------
    @Transactional(readOnly = true)
    public Gameboard findGameboardById(Integer id)throws DataAccessException{
        Optional<Gameboard> b = gameboardRepository.findGameboardById(id);
        return b.isEmpty()?null:b.get();
    }

    // SAVES--------------------------------------------------------------------------------
    @Transactional
    public Gameboard save(Gameboard gameboard) throws DataAccessException {
        gameboardRepository.save(gameboard);
        return gameboard;
    }

    @Transactional
    public Gameboard updateGameboard(@Valid Gameboard gameboard, Integer id) {
        Gameboard gameboardToUpdate = findGameboardById(id);
        BeanUtils.copyProperties(gameboard, gameboardToUpdate, "id");
        return gameboardRepository.save(gameboardToUpdate);
    }


    // DELETE--------------------------------------------------------------------------------
    @Transactional
    public void delete(Integer id) {
        gameboardRepository.deleteById(id);
    }

    // FUNCTIONS--------------------------------------------------------------------------------

    /* 
    @Transactional(readOnly = true)
    public List<Rope> getRopesByColor(Integer gameboardId, Color color) {
        Gameboard gameboard = gameboardRepository.findById(gameboardId)
            .orElseThrow(() -> new ResourceNotFoundException("Gameboard", "id", gameboardId));
        
        return ropeRepository.findByColorAndGameboard(color, gameboard);
    }

    */

    @Transactional(readOnly = true)
    public Rope getRope(Integer gameboardId, Color color, Integer numberCarabiners) {
        List<Rope> ropes = ropeRepository.findAllByColorAndGameboardIdOrdered(color, gameboardId);

        if (ropes.isEmpty()) {
            throw new IllegalStateException("No ropes found for the specified color and gameboard.");
        }

        return  ropes.get(numberCarabiners);
        
    }

    @Transactional(readOnly = true)
    public GameboardDTO getGameboardWithHoldsDTO(String matchCode) {
        Gameboard gameboard = gameboardRepository.findByMatchCode(matchCode)
            .orElseThrow(() -> new IllegalStateException("Gameboard not found for match code: " + matchCode));

        GameboardDTO dto = new GameboardDTO();
        dto.setId(gameboard.getId());
        dto.setRopes(gameboard.getRopes()); // si lo necesitas
        dto.setSections(gameboard.getSections().stream()
            .map(SectionMapper::toDTO)
            .collect(Collectors.toList()));

        return dto;
    }






}
