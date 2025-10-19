package es.us.dp1.lx_xy_24_25.Rocodromo.sections;

import es.us.dp1.lx_xy_24_25.Rocodromo.stages.StageDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SectionDTO {
    private Integer id;
    private Integer level;
    private StageDTO stageLeft;
    private StageDTO stageRight;
}
