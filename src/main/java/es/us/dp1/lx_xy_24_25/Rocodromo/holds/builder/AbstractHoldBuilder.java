package es.us.dp1.lx_xy_24_25.Rocodromo.holds.builder;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;

public abstract class AbstractHoldBuilder implements HoldBuilder {

    protected String name;
    protected Color holdColor;
    protected Boolean isThereAPlayer;
    protected Boolean isTargetHold;
    protected Double positionX;
    protected Double positionY;
    protected Player occupiedBy;

    @Override
    public HoldBuilder withName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public HoldBuilder withHoldColor(Color holdColor) {
        this.holdColor = holdColor;
        return this;
    }

    @Override
    public HoldBuilder withIsThereAPlayer(Boolean isThereAPlayer) {
        this.isThereAPlayer = isThereAPlayer;
        return this;
    }

    @Override
    public HoldBuilder withIsTargetHold(Boolean isTargetHold) {
        this.isTargetHold = isTargetHold;
        return this;
    }

    @Override
    public HoldBuilder withPositionX(Double positionX) {
        this.positionX = positionX;
        return this;
    }

    @Override
    public HoldBuilder withPositionY(Double positionY) {
        this.positionY = positionY;
        return this;
    }

    @Override
    public HoldBuilder withOccupiedBy(Player occupiedBy) {
        this.occupiedBy = occupiedBy;
        return this;
    }
    
}
