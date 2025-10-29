package es.us.dp1.lx_xy_24_25.Rocodromo.ropes.builder;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.Gameboard;

public abstract class AbstractRopeBuilder implements RopeBuilder{

    protected String name;
    protected Color ropeColor;
    protected Double length;
    protected Integer numberCarabiners;
    protected Gameboard gameboard;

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

    public RopeBuilder withNumberCarabiners(Integer numberCarabiners) {
        this.numberCarabiners = numberCarabiners;
        return this;
    }


    @Override
    public RopeBuilder withGameboard(Gameboard gameboard) {
        this.gameboard = gameboard;
        return this;
    }

    
}
