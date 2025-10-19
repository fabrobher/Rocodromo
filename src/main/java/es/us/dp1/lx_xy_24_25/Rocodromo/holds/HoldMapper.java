package es.us.dp1.lx_xy_24_25.Rocodromo.holds;

import java.util.List;
import java.util.stream.Collectors;

public class HoldMapper {

    public static HoldDTO toDTO(Hold hold) {
        HoldDTO dto = new HoldDTO();
        dto.setId(hold.getId());
        dto.setName(hold.getName());
        dto.setHoldColor(hold.getHoldColor());
        dto.setPosition_x(hold.getPosition_x());
        dto.setPosition_y(hold.getPosition_y());
        dto.setIsThereAPlayer(hold.getIsThereAPlayer());
        dto.setIsTargetHold(hold.getIsTargetHold());

        if (hold.getOccupiedBy() != null && hold.getOccupiedBy().getUser() != null) {
            dto.setOccupiedByUsername(hold.getOccupiedBy().getUser().getUsername());
        }

        return dto;
    }

    public static List<HoldDTO> toDTOList(List<Hold> holds) {
        return holds.stream().map(HoldMapper::toDTO).collect(Collectors.toList());
    }
}
