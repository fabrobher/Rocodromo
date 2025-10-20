package es.us.dp1.lx_xy_24_25.Rocodromo.players.builder;

import java.util.List;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.LobbyActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.Match;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;

public abstract class AbstractPlayerBuilder implements PlayerBuilder {

    protected String username;
    protected List<Rope> ropesInventory;
    protected Integer numberCarabiners;
    protected Integer numberTurns;
    protected Integer totalErrors;

    protected PlayerActions playerState;
    protected LobbyActions lobbyState;
    protected Hold currentHold;
    protected boolean isSticked;
    protected boolean isStartLineCrossed;
    protected User user;
    protected Match match;
    protected boolean hasTakenRopeThisTurn;


    @Override
    public PlayerBuilder withUsername(String username) {
        this.username = username;
        return this;
    }

    @Override
    public PlayerBuilder withRopesInventory(List<Rope> ropesInventory) {
        this.ropesInventory = ropesInventory;
        return this;
    }

    @Override
    public PlayerBuilder withNumberCarabiners(Integer numberCarabiners) {
        this.numberCarabiners = numberCarabiners;
        return this;
    }

    @Override
    public PlayerBuilder withNumberTurns(Integer numberTurns) {
        this.numberTurns = numberTurns;
        return this;
    }

    @Override
    public PlayerBuilder withTotalErrors(Integer totalErrors) {
        this.totalErrors = totalErrors;
        return this;
    }

    public PlayerBuilder withPlayerState(PlayerActions playerState) {
        this.playerState = playerState;
        return this;
    }

    @Override
    public PlayerBuilder withCurrentHold(Hold currentHold) {
        this.currentHold = currentHold;
        return this;
    }

    @Override
    public PlayerBuilder withIsStartLineCrossed(boolean isStartLineCrossed) {
        this.isStartLineCrossed = isStartLineCrossed;
        return this;
    }

    @Override
    public PlayerBuilder withSticked(boolean isSticked) {
        this.isSticked = isSticked;
        return this;
    }

    @Override
    public PlayerBuilder withUser(User user) {
        this.user = user;
        return this;
    }

    @Override
    public PlayerBuilder withMatch(Match match) {
        this.match = match;
        return this;
    }

    public PlayerBuilder  withLobbyState(LobbyActions lobbyState){
        this.lobbyState = lobbyState;
        return this;
    }


    @Override
    public PlayerBuilder withHasTakenRopeThisTurn(boolean hasTakenRopeThisTurn) {
        this.hasTakenRopeThisTurn = hasTakenRopeThisTurn;
        return this;
    }
    
}