package es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder;

import java.util.List;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;

public abstract class AbstractStageBuilder implements StageBuilder {

    protected String name;
    // protected List<Hold> holds; // Sef inicializan ya en el Concrete Stage
    protected Integer level;

    @Override
    public StageBuilder withName(String name) {
        this.name = name;
        return this;
    }


    @Override
    public StageBuilder withLevel(Integer level) {
        this.level = level;
        return this;
    }
    
}
