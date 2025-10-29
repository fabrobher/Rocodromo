package es.us.dp1.lx_xy_24_25.Rocodromo.holds.builder;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;

@BuilderPattern.ConcreteBuilder(participants = {Hold.class})
public class ConcreteHoldBuilder extends AbstractHoldBuilder {

    @Override
    public Hold build() {
        Hold hold = new Hold();
        hold.setName(name);
        hold.setHoldColor(holdColor);
        hold.setIsThereAPlayer(isThereAPlayer);
        hold.setIsTargetHold(false);
        hold.setPosition_x(positionX);
        hold.setPosition_y(positionY);
        hold.setOccupiedBy(occupiedBy);
        hold.setStage(stage);
        return hold;
    }
    


}
