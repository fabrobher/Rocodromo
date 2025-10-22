package es.us.dp1.lx_xy_24_25.Rocodromo.players.builder;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;


@BuilderPattern.ConcreteBuilder(participants = {Player.class})
public class ConcretePlayerBuilder extends AbstractPlayerBuilder {

    @Override
    public Player build() {
        Player player = new Player();
        player.setUsername(username);
        player.setRopesInventory(ropesInventory);
        player.setNumberCarabiners(numberCarabiners);
        player.setNumberTurns(numberTurns);
        player.setTotalErrors(totalErrors);
        player.setPlayerState(playerState);
        player.setLobbyState(lobbyState);
        player.setCurrentHold(currentHold);
        player.setStartLineCrossed(isStartLineCrossed);
        player.setSticked(isSticked);
        player.setUser(user);
        player.setMatch(match);
        player.setHasTakenRopeThisTurn(hasTakenRopeThisTurn);
        return player;
    }


    
}
