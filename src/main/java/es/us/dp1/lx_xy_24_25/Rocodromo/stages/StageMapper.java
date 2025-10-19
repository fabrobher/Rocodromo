package es.us.dp1.lx_xy_24_25.Rocodromo.stages;

import java.util.stream.Collectors;

import es.us.dp1.lx_xy_24_25.Rocodromo.holds.HoldMapper;

public class StageMapper {

    public static StageDTO toDTO(Stage stage) {
        StageDTO dto = new StageDTO();
        dto.setId(stage.getId());
        dto.setName(stage.getName());
        dto.setLevel(stage.getLevel());

        if (stage.getHolds() != null) {
            dto.setHolds(stage.getHolds().stream()
                .map(HoldMapper::toDTO)
                .collect(Collectors.toList()));
        }

        return dto;
    }
}
