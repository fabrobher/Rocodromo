package es.us.dp1.lx_xy_24_25.Rocodromo.gameboard;

import java.util.List;

import es.us.dp1.lx_xy_24_25.Rocodromo.carabiners.Carabiner;
import es.us.dp1.lx_xy_24_25.Rocodromo.model.BaseEntity;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import es.us.dp1.lx_xy_24_25.Rocodromo.sections.Section;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Gameboard extends BaseEntity {
    

    @OneToMany
    List<Rope> ropes;

    @OneToMany
    List<Section> sections;
    
    @OneToMany
    List<Carabiner> carabiners;

    

}
