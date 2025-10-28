package es.us.dp1.lx_xy_24_25.Rocodromo.holds;

import org.jpatterns.gof.BuilderPattern;

import com.fasterxml.jackson.annotation.JsonBackReference;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.model.BaseEntity;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "holds")
@BuilderPattern.Product // Indica que esta clase es un producto del patrón de diseño Builder
public class Hold extends BaseEntity {
    
    @NotNull
    @NotBlank
    @Size(min = 1, max = 255)
    String name;

    @Valid
    @Enumerated(EnumType.STRING)
    Color holdColor;

    @Column(name = "is_there_a_player")
    Boolean isThereAPlayer;

    @Column(name = "is_target_hold")
    Boolean isTargetHold;


    @NotNull
    @Column(name = "position_x")
    Double position_x;

    @NotNull
    @Column(name = "position_y")
    Double position_y;

    // Modelo bidireccional con Player
    @OneToOne(mappedBy = "currentHold", cascade = CascadeType.PERSIST)
    @JsonBackReference("hold-player") //  marca el lado "hijo" de la relación
    private Player occupiedBy;

    // Modelo bidireccional con Stage
    @ManyToOne()
    @JoinColumn(name = "stage_id")
    @JsonBackReference("stage-holds")
    private Stage stage;


    public Boolean isOccupied() {
        return this.occupiedBy != null;
    }





}
