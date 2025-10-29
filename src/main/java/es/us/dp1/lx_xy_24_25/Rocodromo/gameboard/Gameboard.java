package es.us.dp1.lx_xy_24_25.Rocodromo.gameboard;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import es.us.dp1.lx_xy_24_25.Rocodromo.model.BaseEntity;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import es.us.dp1.lx_xy_24_25.Rocodromo.sections.Section;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Gameboard extends BaseEntity {
    

    @OneToMany(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "gameboard_id")
    @JsonManagedReference
    List<Rope> ropes;

    @OneToMany(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "gameboard_id")
    List<Section> sections;


    

}
