package es.us.dp1.lx_xy_24_25.Rocodromo.ropes.builder;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;

public abstract class AbstractRopeBuilder implements RopeBuilder{

    protected String name;
    protected Color ropeColor;
    protected Double length;
    protected Integer numberCarabiners;

    @Override
    public RopeBuilder withName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public RopeBuilder withColor(Color ropeColor) {
        this.ropeColor = ropeColor;
        return this;
    }

    @Override
    public RopeBuilder withLength(Double length) {
        this.length = length;
        return this;
    }

    @Override
    public RopeBuilder withNumberCarabiners(Integer numberCarabiners) {
        this.numberCarabiners = numberCarabiners;
        return this;
    }
    
}
