package es.us.dp1.lx_xy_24_25.Rocodromo.ropes;

import org.jpatterns.gof.BuilderPattern;

import com.fasterxml.jackson.annotation.JsonBackReference;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.Gameboard;
import es.us.dp1.lx_xy_24_25.Rocodromo.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "ropes")
@BuilderPattern.Product // Indica que esta clase es un producto del patrón de diseño Builder
public class Rope extends BaseEntity{

    @NotNull
    @NotBlank
    @Size(min = 1, max = 255)
    String name;

    @Valid
    @Enumerated(EnumType.STRING)
    Color ropeColor;

    @NotNull
    @DecimalMin("10.0")
    @DecimalMax("555.5")
    Double length;

    @NotNull
    @Column(name = "number_carabiners")
    Integer numberCarabiners;

    @ManyToOne
    @JoinColumn(name = "gameboard_id")
    @JsonBackReference
    private Gameboard gameboard;

    public boolean isCarabined() {
        return numberCarabiners >= 1;
    }


    
    
}
