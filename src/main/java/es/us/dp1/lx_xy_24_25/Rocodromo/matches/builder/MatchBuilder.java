package es.us.dp1.lx_xy_24_25.Rocodromo.matches.builder;

import java.time.LocalDateTime;
import java.util.List;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.StatusGame;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.Match;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;

@BuilderPattern.Builder
public interface MatchBuilder {    
    MatchBuilder withCreator(User creator);
    MatchBuilder withCode(String code);
    MatchBuilder withStart(LocalDateTime startDate);        
    MatchBuilder withName(String name); 
    MatchBuilder withPublic(Boolean isPublic);
    MatchBuilder withStatus(StatusGame status);
    MatchBuilder withWinners(List<String> winners);
    MatchBuilder withCurrentPayerTurn(Player currentTurnPlayer);
    MatchBuilder withIsFinalRound(boolean isFinalRound);
    MatchBuilder withTurnsToEnd(Integer turnsToEnd);
    Match build();
}
