package es.us.dp1.lx_xy_24_25.Rocodromo.holds.builder;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;

public abstract class AbstractHoldBuilder implements HoldBuilder {

    protected String name;
    protected Color holdColor;
    protected Boolean isThereAPlayer;
    protected Boolean isTargetHold;
    protected Double positionX;
    protected Double positionY;
    protected Player occupiedBy;
    protected Stage stage;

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

    @Override
    public HoldBuilder withStage(Stage stage) {
        this.stage = stage;
        return this;
    }
    
}
