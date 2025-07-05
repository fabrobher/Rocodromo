package es.us.dp1.lx_xy_24_25.Rocodromo.ropes.builder;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;

@BuilderPattern.Builder
public interface RopeBuilder {
    RopeBuilder withName(String name);
    RopeBuilder withColor(Color ropeColor);
    RopeBuilder withLength(Double length);
    RopeBuilder withNumberCarabiners(Integer numberCarabiners);
    Rope build();

    
}
