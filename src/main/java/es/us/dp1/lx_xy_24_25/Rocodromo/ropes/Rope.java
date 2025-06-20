package es.us.dp1.lx_xy_24_25.Rocodromo.ropes;

import java.util.List;

import es.us.dp1.lx_xy_24_25.Rocodromo.carabiners.Carabiner;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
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
public class Rope extends BaseEntity{

    @NotNull
    @NotBlank
    @Size(min = 1, max = 255)
    String name;

    @Valid
    @Enumerated(EnumType.STRING)
    Color ropeColor;

    @NotNull
    @DecimalMin("1.0")
    @DecimalMax("4.0")
    Double length;

    @NotNull
    @Column(name = "is_Carabined")
    Boolean isCarabined;

    @OneToMany
    List<Carabiner> carabiners;


    
    
}
