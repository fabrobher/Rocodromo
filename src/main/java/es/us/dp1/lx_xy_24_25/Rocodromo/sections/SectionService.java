package es.us.dp1.lx_xy_24_25.Rocodromo.sections;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SectionService {

    public SectionRepository sectionRepository;

    @Autowired
    public SectionService(SectionRepository sectionRepository) {
        this.sectionRepository = sectionRepository;
    }
    // GETS--------------------------------------------------------------------------------
    @Transactional(readOnly = true)
	public Collection<Section> findAll() {
		return (List<Section>) sectionRepository.findAll();
	}
    
    @Transactional(readOnly = true)
    public Section findSectionById(Integer id)throws DataAccessException{
        Optional<Section> s = sectionRepository.findBySectionId(id);
        return s.isEmpty()?null:s.get();
    }

    @Transactional(readOnly = true)
    public Section findSectionByLevel(Integer level) {
        return sectionRepository.findByLevel(level);
    }
    
    // SAVE--------------------------------------------------------------------------------
    @Transactional
    public Section save(Section section) throws DataAccessException {
        sectionRepository.save(section);
        return section;
    }

    

    
}
