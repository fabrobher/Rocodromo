package es.us.dp1.lx_xy_24_25.Rocodromo.players.builder;

import java.util.List;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.LobbyActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.Match;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;

@BuilderPattern.Builder
public interface PlayerBuilder {
    PlayerBuilder withUsername(String username);
    PlayerBuilder withRopesInventory(List<Rope> ropesInventory);
    PlayerBuilder withNumberCarabiners(Integer numberCarabiners);
    PlayerBuilder withNumberTurns(Integer numberTurns);
    PlayerBuilder withTotalErrors(Integer totalErrors);

    PlayerBuilder withPlayerState(PlayerActions playerState);
    PlayerBuilder withLobbyState(LobbyActions lobbyState);
    PlayerBuilder withCurrentHold(Hold currentHold);
    PlayerBuilder withIsStartLineCrossed(boolean isStartLineCrossed);
    PlayerBuilder withSticked(boolean isSticked);
    PlayerBuilder withUser(User user);
    PlayerBuilder withMatch(Match match);
    PlayerBuilder withHasTakenRopeThisTurn(boolean hasTakenRopeThisTurn);

    Player build();
    
}
