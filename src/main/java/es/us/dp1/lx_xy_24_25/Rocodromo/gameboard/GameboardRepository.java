package es.us.dp1.lx_xy_24_25.Rocodromo.gameboard;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface GameboardRepository extends CrudRepository<Gameboard,Integer> {

    @Query("SELECT b FROM Gameboard b")
    List<Gameboard> findAll();


    @Query("SELECT b FROM Gameboard b WHERE b.id =?1")
    Optional<Gameboard> findGameboardById(Integer id)throws DataAccessException;

    @Query("SELECT m.gameboard FROM Match m WHERE m.code = :code")
    Optional<Gameboard> findByMatchCode(@Param("code") String code);

}
