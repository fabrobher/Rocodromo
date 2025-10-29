package es.us.dp1.lx_xy_24_25.Rocodromo.sections.builder;

import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;

public abstract class AbstractSectionBuilder implements SectionBuilder{

    protected Integer level;
    protected Stage stageLeft;
    protected Stage stageRight;

    @Override
    public SectionBuilder withLevel(Integer level) {
        this.level = level;
        return this;
    }

    @Override
    public SectionBuilder withStageLeft(Stage stageLeft) {
        this.stageLeft = stageLeft;
        return this;
    }

    @Override
    public SectionBuilder withStageRight(Stage stageRight) {
        this.stageRight = stageRight;
        return this;
    }
    
}
