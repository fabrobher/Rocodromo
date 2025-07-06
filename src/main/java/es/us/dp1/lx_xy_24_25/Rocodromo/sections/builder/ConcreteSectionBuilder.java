package es.us.dp1.lx_xy_24_25.Rocodromo.sections.builder;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.sections.Section;

@BuilderPattern.ConcreteBuilder(participants = {Section.class})
public class ConcreteSectionBuilder extends AbstractSectionBuilder{

    @Override
    public Section build() {
        Section section = new Section();
        section.setLevel(level);
        section.setStageLeft(stageLeft);
        section.setStageRight(stageRight);
        return section;
    }

}
