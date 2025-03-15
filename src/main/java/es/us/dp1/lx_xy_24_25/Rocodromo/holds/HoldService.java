package es.us.dp1.lx_xy_24_25.Rocodromo.holds;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HoldService {

    @Autowired
    public HoldRepository holdRepository;

    public HoldService(HoldRepository holdRepository){
        this.holdRepository = holdRepository;
    }

    @Transactional(readOnly = true)
    public List<Hold> getAllHolds(){
        return holdRepository.findAll();
    }
    
    @Transactional
    public Hold save(Hold h) {
        return holdRepository.save(h);
    }

    





}
