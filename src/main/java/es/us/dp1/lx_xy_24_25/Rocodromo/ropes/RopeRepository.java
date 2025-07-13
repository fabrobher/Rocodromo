package es.us.dp1.lx_xy_24_25.Rocodromo.ropes;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.Gameboard;

@Repository
public interface RopeRepository extends CrudRepository<Rope, Integer> {

    @Query("SELECT r FROM Rope r")
    List<Rope> findAll();


    @Query("SELECT r FROM Rope r WHERE r.ropeColor =?1")
    List<Rope> findByRopeColor(Color ropeColor) throws DataAccessException;
    

    @Query("SELECT r FROM Rope r WHERE r.id =?1")
    Optional<Rope> findByRopeId(Integer id)throws DataAccessException;


    @Query("SELECT r FROM Rope r WHERE r.ropeColor = :color AND r IN (SELECT g.ropes FROM Gameboard g WHERE g.id = :gameboardId) ORDER BY r.length ASC")
    List<Rope> findAllByColorAndGameboardIdOrdered(@Param("color") Color color, @Param("gameboardId") Integer gameboardId);



    
}
