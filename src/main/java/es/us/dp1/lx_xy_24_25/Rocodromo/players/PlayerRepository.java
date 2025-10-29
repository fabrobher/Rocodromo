package es.us.dp1.lx_xy_24_25.Rocodromo.players;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import jakarta.transaction.Transactional;

@Repository
public interface PlayerRepository extends CrudRepository<Player, Integer> {

    @Query("SELECT p FROM Player p")
    List<Player> findAll();

    @Query("SELECT p FROM Player p WHERE p.id =?1")
    Optional<Player> findByPlayerId(Integer id)throws DataAccessException;


    @Query("SELECT p FROM Player p WHERE p.username =?1")
    Optional<Player> findByPlayerName(String username)throws DataAccessException;

    Optional<Player> findByUser(User user);

    @Query("SELECT p FROM Player p WHERE p.user.username = :username AND p.match.code = :matchCode")
    Optional<Player> findByUsernameAndMatchCode(@Param("username") String username, @Param("matchCode") String matchCode);

    @Modifying
    @Transactional
    @Query("delete from Player p where p.user.id = :userId")
    void deleteByUserId(@Param("userId") Integer userId);


    @Modifying
    @Transactional
    @Query("DELETE FROM Player p WHERE p.match.id = :matchId")
    void deleteAllByMatchId(@Param("matchId") Integer matchId);


    
    



    




    
}
