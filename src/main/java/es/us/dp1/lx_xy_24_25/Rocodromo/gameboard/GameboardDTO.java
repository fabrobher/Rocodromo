package es.us.dp1.lx_xy_24_25.Rocodromo.gameboard;

import java.util.List;
import es.us.dp1.lx_xy_24_25.Rocodromo.sections.SectionDTO;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GameboardDTO {
    private Integer id;
    private List<SectionDTO> sections;
    private List<Rope> ropes; // opcional si el frontend necesita mostrarlas
}
