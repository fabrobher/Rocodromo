package es.us.dp1.lx_xy_24_25.Rocodromo.players;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerMovedDTO {
    private String username;
    private Integer holdId;
    private Integer level;
    private double distance;
    private String color;
}