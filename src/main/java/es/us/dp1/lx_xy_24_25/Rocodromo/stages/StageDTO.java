package es.us.dp1.lx_xy_24_25.Rocodromo.stages;

import java.util.List;

import es.us.dp1.lx_xy_24_25.Rocodromo.holds.HoldDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StageDTO {
    private Integer id;
    private String name;
    private Integer level;
    private List<HoldDTO> holds;
}
