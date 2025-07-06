package es.us.dp1.lx_xy_24_25.Rocodromo.stages;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.lx_xy_24_25.Rocodromo.holds.HoldRepository;

@Service
public class StageService {

    
    public StageRepository stageRepository;

    
    public HoldRepository  holdRepository;
    
    @Autowired
    public StageService(StageRepository stageRepository, HoldRepository holdRepository) {
        this.stageRepository = stageRepository;
        this.holdRepository = holdRepository;
    }

    // GETS--------------------------------------------------------------------------------
    @Transactional(readOnly = true)
    public List<Stage> getAllStages() {
        return stageRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Stage getStageById(Integer id ){
        Optional<Stage> stage = stageRepository.findById(id);
        return stage.isEmpty() ? null: stage.get();
    }

    @Transactional(readOnly = true)
    public List<Stage> getAllStagesByLevel(Integer level) {
        return stageRepository.findAllStagesByLevel(level);
    }

    // SAVE--------------------------------------------------------------------------------
    @Transactional
    public Stage save(Stage s) {
        return stageRepository.save(s);
    }


    
}
