package es.us.dp1.lx_xy_24_25.Rocodromo.matches.builder;

import java.time.LocalDateTime;
import java.util.ArrayList;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.Gameboard;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.Match;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.builder.ConcretePlayerBuilder;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;

@BuilderPattern.ConcreteBuilder(participants = {Match.class})
public class StandardMatchBuilder extends AbstractMatchBuilder{


    @Override
    public Match build() {
        Match match = new Match();
        match.setName(name);
        match.setCreator(creator);
        match.setCode(code);
        match.setStartDate(startDate);
        match.setIsPublic(isPublic);
        initializeMatch(match);
        return match;
    }




    public void initializeMatch(Match match) {
        // Create a new ChessBoard for the match
        Gameboard gameBoard = new Gameboard();
        //Initialize the player creator
        initiazePlayers(match.getCreator(), match);
        // Initialize the pieces on the chessboard
        initializePieces(gameBoard);
        // Associate the ChessBoard with the match
        match.setGameboard(gameBoard);
        // Set the start time for the match; this could be the current time or the provided time
        if(startDate!=null)
            match.setStartDate(startDate);
        else
            match.setStartDate(startDate);(LocalDateTime.now());
        // Optionally set turn duration and other match properties
        match.setTurnDuration(600L); // 10 minutes per turn, example
    }


    public void initiazePlayers(User creator, Match match) {
        if(match.getPlayers() == null) {
            match.setPlayers(new ArrayList<Player>());
        }

        String username = creator.getUsername();
        if (username == null || username.isEmpty()) {
            throw new IllegalArgumentException("Username is required"); 
        }

        // Crear un nuevo jugador
        Player player = new ConcretePlayerBuilder()
                            .withUsername(username)
                            .withRopesInventory(new ArrayList<>())
                            .withNumberCarabiners(2)
                            .withPlayerState(PlayerActions.WAITING)
                            .withCurrentHold(null)
                            .withSticked(false)
                            .build();

        match.getPlayers().add(player);
    }

    
}
