package es.us.dp1.lx_xy_24_25.Rocodromo.matches;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;

@Repository
public interface MatchRepository extends CrudRepository<Match,Integer> {
    
    @Query("SELECT m FROM Match m")
    List<Match> findAll();

    @Query("SELECT m FROM Match m WHERE m.id =?1")
    Optional<Match> findMatchById(Integer id)throws DataAccessException;

    @Query("SELECT c FROM Match c WHERE c.code =?1")
    Match findByCode(String code);

    List<Match> findByCreator(User creator);



}
