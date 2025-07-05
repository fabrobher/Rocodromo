package es.us.dp1.lx_xy_24_25.Rocodromo.ropes.builder;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;

@BuilderPattern.ConcreteBuilder(participants = {Rope.class})
public class ConcreteRopeBuilder extends AbstractRopeBuilder {

    @Override
    public Rope build() {
        Rope rope = new Rope();
        rope.setName(name);
        rope.setRopeColor(ropeColor);
        rope.setLength(length);
        rope.setNumberCarabiners(numberCarabiners);
        return rope;
    }



    
}
