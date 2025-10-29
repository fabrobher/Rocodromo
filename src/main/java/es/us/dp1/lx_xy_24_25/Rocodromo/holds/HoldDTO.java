package es.us.dp1.lx_xy_24_25.Rocodromo.holds;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HoldDTO {
    private Integer id;
    private String name;
    private Color holdColor;
    private Double position_x;
    private Double position_y;
    private Boolean isThereAPlayer;
    private Boolean isTargetHold;
    private String occupiedByUsername; // Solo el nombre del jugador
}
