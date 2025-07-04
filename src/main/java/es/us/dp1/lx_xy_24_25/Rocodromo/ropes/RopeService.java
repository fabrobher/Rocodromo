package es.us.dp1.lx_xy_24_25.Rocodromo.ropes;

import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.exceptions.ResourceNotFoundException;

@Service
public class RopeService {

    public RopeRepository ropeRepository;

    @Autowired
    public RopeService(RopeRepository ropeRepository) {
        this.ropeRepository = ropeRepository;
    }
    

    // GETS--------------------------------------------------------------------------------
    @Transactional(readOnly = true)
	public Collection<Rope> findAll() {
		return (List<Rope>) ropeRepository.findAll();
	}

    @Transactional(readOnly = true)
	public Rope findRopeById(int id) throws DataAccessException {
		return ropeRepository.findByRopeId(id).orElseThrow(() -> new ResourceNotFoundException("Rope", "ID", id));
	}

     @Transactional(readOnly = true)
    public List<Rope> findRopesByColor(Color ropeColor) {
        return ropeRepository.findByRopeColor(ropeColor);
    }

    // SAVE--------------------------------------------------------------------------------
    @Transactional
    public Rope save(Rope r) {
        return ropeRepository.save(r);
    }

    // DELETE--------------------------------------------------------------------------------
    @Transactional
    public void delete(Integer id) {
        ropeRepository.deleteById(id);
    }
}
