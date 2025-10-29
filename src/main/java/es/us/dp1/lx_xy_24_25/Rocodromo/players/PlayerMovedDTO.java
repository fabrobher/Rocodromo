package es.us.dp1.lx_xy_24_25.Rocodromo.players;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlayerMovedDTO {
    private String username; // nombre del jugador que se mueve
    private Integer holdId;  // id del hold al que se mueve
}
