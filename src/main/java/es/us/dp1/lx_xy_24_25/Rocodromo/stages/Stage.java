package es.us.dp1.lx_xy_24_25.Rocodromo.stages;

import java.util.ArrayList;
import java.util.List;

import org.jpatterns.gof.BuilderPattern;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.model.BaseEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
@Table(name = "stages")
@BuilderPattern.Product // Indica que esta clase es un producto del patrón de diseño Builder

public class Stage extends BaseEntity{

    @NotNull
    @NotBlank
    @Size(min = 1, max = 255)
    String name;

    

    @ElementCollection(targetClass = Color.class)
    @CollectionTable(name = "stage_bottom_colors", joinColumns = @JoinColumn(name = "stage_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "color")
    List<Color> bottomColors;

    @ElementCollection(targetClass = Color.class)
    @CollectionTable(name = "stage_top_colors", joinColumns = @JoinColumn(name = "stage_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "color")
    List<Color> topColors;

    @Min(1)
    @Max(3)
    Integer level;

    @NotNull
    @OneToMany(mappedBy = "stage", cascade = CascadeType.PERSIST)
    @JsonManagedReference("stage-holds")
    private List<Hold> holds;


    
    
}
