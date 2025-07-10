package es.us.dp1.lx_xy_24_25.Rocodromo.sections.builder;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.sections.Section;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;

@BuilderPattern.Builder
public interface SectionBuilder {

    SectionBuilder withLevel(Integer level);
    SectionBuilder withStageLeft(Stage stageLeft);
    SectionBuilder withStageRight(Stage stageRight);
    Section build();
    
}
