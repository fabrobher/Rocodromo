package es.us.dp1.lx_xy_24_25.Rocodromo.matches;


import java.time.LocalDateTime;
import java.util.List;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.Gameboard;
import es.us.dp1.lx_xy_24_25.Rocodromo.model.NamedEntity;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "matches")
@NoArgsConstructor  // Genera un constructor sin argumentos para la clase
@AllArgsConstructor // Genera un constructor con todos los argumentos para la clase
@BuilderPattern.Product // Indica que esta clase es un producto del patrón de diseño Builder
public class Match extends NamedEntity{

    @NotBlank
    String code;

    LocalDateTime startDate;

    LocalDateTime endDate;

    Boolean isPublic;

    @OneToOne(cascade = CascadeType.PERSIST) // Al guardar un match tambien se guarda el Gameboard asociado
    Gameboard gameboard;

    @ManyToMany
    List<User> users;
    
    @ManyToOne
    User creator;

    @ManyToMany(cascade = CascadeType.PERSIST)
    List<Player> players;

    
    
    
}
