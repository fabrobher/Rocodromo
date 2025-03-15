package es.us.dp1.lx_xy_24_25.Rocodromo.ropes;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;

@Service
public class RopeService {

    @Autowired
    public RopeRepository ropeRepository;

    public RopeService(RopeRepository ropeRepository) {
        this.ropeRepository = ropeRepository;
    }
    

    @Transactional(readOnly = true)
    public List<Rope> getAllRopes() {
        return ropeRepository.findAll();
    }


    @Transactional
    public Rope save(Rope r) {
        return ropeRepository.save(r);
    }

    @Transactional(readOnly = true)
    public List<Rope> getRopesByColor(Color ropeColor) {
        return ropeRepository.findByRopeColor(ropeColor);
    }

    @Transactional
    public void delete(Integer id) {
        ropeRepository.deleteById(id);
    }
}
