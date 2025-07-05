package es.us.dp1.lx_xy_24_25.Rocodromo.matches.builder;

import java.time.LocalDateTime;

import org.jpatterns.gof.BuilderPattern;

import com.fasterxml.jackson.databind.deser.DataFormatReaders.Match;

import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;

@BuilderPattern.Builder
public interface MatchBuilder {    
    MatchBuilder withCreator(User creator);
    MatchBuilder withCode(String code);
    MatchBuilder withStart(LocalDateTime startDate);        
    MatchBuilder withName(String ame); 
    MatchBuilder withPublic(Boolean isPublic);       
    Match build();
}
