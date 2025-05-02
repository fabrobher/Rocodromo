package es.us.dp1.lx_xy_24_25.Rocodromo.carabiners;

import es.us.dp1.lx_xy_24_25.Rocodromo.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "carabiners")
public class Carabiner extends BaseEntity{

    @NotNull
    @NotBlank
    @Size(min = 1, max = 255)
    String name;
    
}
