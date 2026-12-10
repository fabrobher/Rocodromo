package es.us.dp1.lx_xy_24_25.Rocodromo.matches;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import jakarta.persistence.LockModeType;
import jakarta.transaction.Transactional;

@Repository
public interface MatchRepository extends CrudRepository<Match,Integer> {
    
    @Query("SELECT m FROM Match m")
    List<Match> findAll();

    @Query("SELECT m FROM Match m WHERE m.id =?1")
    Optional<Match> findMatchById(Integer id)throws DataAccessException;

    @Query("SELECT c FROM Match c WHERE c.code =?1")
    Match findByCode(String code);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT m FROM Match m WHERE m.code = ?1")
    Match findByCodeForUpdate(String code);

    List<Match> findByCreator(User creator);

    // Borra matches cuyo creator.id = :creatorId
    @Modifying
    @Transactional
    @Query("delete from Match m where m.creator.id = :creatorId")
    void deleteByCreatorId(@Param("creatorId") Integer creatorId);


     // Devuelve matches cuyo creator.id = :creatorId (método requerido por UserService)
    @Query("select m from Match m where m.creator.id = :creatorId")
    List<Match> findByCreatorId(@Param("creatorId") Integer creatorId);
}




