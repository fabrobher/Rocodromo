package es.us.dp1.lx_xy_24_25.Rocodromo.holds;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;


@Repository
public interface HoldRepository extends CrudRepository<Hold,Integer> {

    @Query("SELECT h FROM Hold h")
    List<Hold> findAll();


    @Query("SELECT h FROM Hold h WHERE h.name =?1")
    Optional<Hold> findByName(String name)throws DataAccessException;

    @Query("SELECT h FROM Hold h WHERE h.id =?1")
    Optional<Hold> findByHoldId(Integer id)throws DataAccessException;

    @Query("SELECT h FROM Hold h WHERE h.holdColor =?1")
    List<Hold> findByHoldColor(Color holdColor) throws DataAccessException;
    
}