package es.us.dp1.lx_xy_24_25.Rocodromo.matches;


import java.time.LocalDateTime;
import java.util.List;

import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.Gameboard;
import es.us.dp1.lx_xy_24_25.Rocodromo.model.NamedEntity;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "matches")
public class Match extends NamedEntity{

    @NotBlank
    String code;

    LocalDateTime startDate;

    LocalDateTime endDate;

    Boolean isPublic;


    @OneToOne
    Gameboard gameboard;

    @ManyToMany
    List<User> users;
    
    @ManyToOne
    User creator;

    @ManyToMany
    List<Player> players;

    
    
    
}
