package es.us.dp1.lx_xy_24_25.Rocodromo.holds.builder;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;

@BuilderPattern.Builder
public interface HoldBuilder {
    HoldBuilder withName(String name);
    HoldBuilder withHoldColor(Color holdColor);
    HoldBuilder withIsThereAPlayer( Boolean isThereAPlayer);
    HoldBuilder withPositionX(Double positionX);
    HoldBuilder withPositionY(Double positionY);
    HoldBuilder withOccupiedBy(Player occupiedBy);
    HoldBuilder withStage(Stage stage);
    Hold build();
    
}
