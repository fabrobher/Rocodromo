package es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder;

import java.util.List;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;

@BuilderPattern.Builder
public interface StageBuilder {

    StageBuilder withName(String name);
    // StageBuilder withHolds(List<Hold> holds); Sef inicializan ya en el Concrete Stage
    StageBuilder withLevel(Integer level);
    Stage build();
    
}
