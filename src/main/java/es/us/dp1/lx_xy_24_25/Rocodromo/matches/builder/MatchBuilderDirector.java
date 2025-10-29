package es.us.dp1.lx_xy_24_25.Rocodromo.matches.builder;

import java.util.Map;
import java.util.Set;

import org.jpatterns.gof.BuilderPattern;
import org.springframework.stereotype.Component;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.MatchType;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.Match;

@Component
@BuilderPattern.Director(participants = {Match.class, StandardMatchBuilder.class})
public class MatchBuilderDirector {
    Map<MatchType, MatchBuilder> builders=Map.of(MatchType.Standard, new StandardMatchBuilder());

    public MatchBuilder ofType(MatchType type) {        
        if(!builders.containsKey(type)) 
            throw new IllegalArgumentException("Unsupported match type: " + type);        
        return builders.get(type);
    }

    public Set<MatchType> getSupportedMatchTypes() {
        return builders.keySet();
    }
}
