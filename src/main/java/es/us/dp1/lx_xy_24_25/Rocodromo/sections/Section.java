package es.us.dp1.lx_xy_24_25.Rocodromo.sections;


import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.model.BaseEntity;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "sections")
@BuilderPattern.Product // Indica que esta clase es un producto del patrón de diseño Builder
public class Section extends BaseEntity {

    @NotNull
    @Max(3)
    @Min(1)
    Integer level;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "stage_left_id")
    Stage stageLeft;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "stage_right_id")
    Stage stageRight;
    
}
