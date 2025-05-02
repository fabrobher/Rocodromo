package es.us.dp1.lx_xy_24_25.Rocodromo.stages;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface  StageRepository extends CrudRepository<Stage, Integer> {
    
    @Query("SELECT s FROM Stage s")
    List<Stage> findAll();


    @Query("SELECT s FROM Stage s WHERE s.name =?1")
    Optional<Stage> findByName(String name)throws DataAccessException;

    @Query("SELECT s FROM Stage s WHERE s.id =?1")
    Optional<Stage> findStageById(Integer id)throws DataAccessException;

    @Query("SELECT s FROM Stage s WHERE s.level =?1")
    List<Stage> findAllStagesByLevel(Integer level)throws DataAccessException;


}
