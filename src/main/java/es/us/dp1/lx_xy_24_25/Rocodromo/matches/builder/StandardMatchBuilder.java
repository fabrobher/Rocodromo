package es.us.dp1.lx_xy_24_25.Rocodromo.matches.builder;

import java.time.LocalDateTime;
import java.util.ArrayList;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.Gameboard;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.Match;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.builder.ConcretePlayerBuilder;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.builder.ConcreteRopeBuilder;
import es.us.dp1.lx_xy_24_25.Rocodromo.sections.Section;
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
        initializePlayers(match.getCreator(), match);
        // Initialize the ropes on the gameboard
        initializeRopes(gameBoard);
        // Associate the ChessBoard with the match
        match.setGameboard(gameBoard);
        // Set the start time for the match; this could be the current time or the provided time
        if(startDate!=null)
            match.setStartDate(startDate);
        else
            match.setStartDate(LocalDateTime.now());

        match.setEndDate(null);

        if(match.getUsers() == null) {
            match.setUsers(new ArrayList<User>());
            match.getUsers().add(creator);
        }
        else match.getUsers().clear();
    }




    public void initializePlayers(User creator, Match match) {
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

    public void initializeRopes(Gameboard gameboard) {
        if(gameboard.getRopes()==null)
            gameboard.setRopes(new ArrayList<Rope>());
        else    gameboard.getRopes().clear();

        // Ropes Green
        for(int i= 0; i<4 ; i++){
            Rope greenRope = new ConcreteRopeBuilder()
                                    .withName("Green Rope " + (i + 1))
                                    .withColor(Color.GREEN)
                                    .withLength(i+1.5) 
                                    .build();
            gameboard.getRopes().add(greenRope);
        }
        
        // Ropes Purple
        for(int i= 0; i<4 ; i++){
            Rope greenRope = new ConcreteRopeBuilder()
                                    .withName("Purple Rope " + (i + 1))
                                    .withColor(Color.PURPLE)
                                    .withLength(i+1.5) 
                                    .build();
            gameboard.getRopes().add(greenRope);
        }
        
        // Red Purple

        for(int i= 0; i<4 ; i++){
            Rope greenRope = new ConcreteRopeBuilder()
                                    .withName("Red Rope " + (i + 1))
                                    .withColor(Color.RED)
                                    .withLength(i+1.5) 
                                    .build();
            gameboard.getRopes().add(greenRope);
        }

        // Orange Purple

        for(int i= 0; i<4 ; i++){
            Rope greenRope = new ConcreteRopeBuilder()
                                    .withName("Orange Rope " + (i + 1))
                                    .withColor(Color.ORANGE)
                                    .withLength(i+1.5) 
                                    .build();
            gameboard.getRopes().add(greenRope);
        }

        // Blue Purple

        for(int i= 0; i<4 ; i++){
            Rope greenRope = new ConcreteRopeBuilder()
                                    .withName("Blue Rope " + (i + 1))
                                    .withColor(Color.BLUE)
                                    .withLength(i+1.5) 
                                    .build();
            gameboard.getRopes().add(greenRope);
        }

        // Validación: Comprobar si hay 20 cuerdas
        if (gameboard.getRopes().size() != 20) {
            throw new IllegalStateException("El gameboard debe tener exactamente 20 cuerdas, pero tiene " + gameboard.getRopes().size());
        }

    }


    public void initializeSections(Gameboard gameboard) {
        if(gameboard.getSections()==null)
            gameboard.setSections(new ArrayList<Section>());
        else    gameboard.getSections().clear();

        

        if (gameboard.getSections().size() < 3) {
            throw new IllegalStateException("El gameboard debe tener al menos 3 secciones, pero tiene " + gameboard.getSections().size());
        }


    }


    
}
