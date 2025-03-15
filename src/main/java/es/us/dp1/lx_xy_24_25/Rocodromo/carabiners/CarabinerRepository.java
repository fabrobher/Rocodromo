package es.us.dp1.lx_xy_24_25.Rocodromo.carabiners;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarabinerRepository  extends CrudRepository<Carabiner, Integer> {

    @Query("SELECT c FROM Carabiner c")
    List<Carabiner> findAll();
    
    @Query("SELECT c FROM Carabiner c WHERE c.id =?1")
    Optional<Carabiner>  findById(Integer id);

} 