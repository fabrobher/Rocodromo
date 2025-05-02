package es.us.dp1.lx_xy_24_25.Rocodromo.carabiners;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CarabinerService {
    
   
    public CarabinerRepository carabinerRepository;

    @Autowired
    public CarabinerService(CarabinerRepository carabinerRepository) {
        this.carabinerRepository = carabinerRepository;
    }

    @Transactional(readOnly = true)
    public List<Carabiner> getAllCarabiners() {
        return carabinerRepository.findAll();
    }

    @Transactional
    public Carabiner save(Carabiner c) {
        return carabinerRepository.save(c);
    }

    @Transactional(readOnly = true)
    public Carabiner getById(Integer id) {
        Optional<Carabiner> c = carabinerRepository.findById(id);
        return c.isEmpty() ? null : c.get();
    }

    @Transactional
    public void delete(Integer id) {
        carabinerRepository.deleteById(id);
    }

    


}
