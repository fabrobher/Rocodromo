package es.us.dp1.lx_xy_24_25.Rocodromo.sections;

import es.us.dp1.lx_xy_24_25.Rocodromo.stages.StageMapper;

public class SectionMapper {

    public static SectionDTO toDTO(Section section) {
        if (section == null) return null;

        SectionDTO dto = new SectionDTO();
        dto.setId(section.getId());
        dto.setLevel(section.getLevel());

        dto.setStageLeft(StageMapper.toDTO(section.getStageLeft()));
        dto.setStageRight(StageMapper.toDTO(section.getStageRight()));

        return dto;
    }
}
