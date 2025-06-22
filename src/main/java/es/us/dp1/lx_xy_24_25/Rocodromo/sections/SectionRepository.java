package es.us.dp1.lx_xy_24_25.Rocodromo.sections;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;

@Repository
public interface SectionRepository extends CrudRepository<Section, Integer> {

    @Query("SELECT s FROM Section s")
    List<Section> findAll();

    @Query("SELECT s FROM Section s WHERE s.id =?1")
    Optional<Section> findBySectionId(Integer id)throws DataAccessException;

    @Query("SELECT s FROM Section s WHERE s.level =?1")
    Section findByLevel(Integer level);
    
}
