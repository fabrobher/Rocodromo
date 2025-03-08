package es.us.dp1.lx_xy_24_25.Rocodromo.stages;

import java.util.List;

import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.model.NamedEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
@Table(name = "stages")
public class Stage extends NamedEntity{

    @NotNull
    @OneToMany
    List<Hold> holds;

    
    
}
