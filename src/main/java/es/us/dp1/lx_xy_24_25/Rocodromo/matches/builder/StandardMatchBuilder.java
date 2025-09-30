package es.us.dp1.lx_xy_24_25.Rocodromo.matches.builder;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.LobbyActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.StatusGame;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.Gameboard;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.Match;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.builder.ConcretePlayerBuilder;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.builder.ConcreteRopeBuilder;
import es.us.dp1.lx_xy_24_25.Rocodromo.sections.Section;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder.Stage10Builder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder.Stage11Builder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder.Stage12Builder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder.Stage1Builder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder.Stage2Builder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder.Stage3Builder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder.Stage4Builder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder.Stage5Builder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder.Stage6Builder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder.Stage7Builder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder.Stage8Builder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder.Stage9Builder;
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
        match.setStatusGame(status);
        match.setResult(result);
        match.setCurrentTurnPlayer(currentTurnPlayer);

        if (name == null || name.isBlank()) throw new IllegalStateException("Match name is required");
        if (code == null || code.isBlank()) throw new IllegalStateException("Match code is required");
        if (creator == null) throw new IllegalStateException("Match creator is required");
        if (isPublic == null) throw new IllegalStateException("Match visibility is required");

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
        // Initialize the sections on the gameboard
        initializeSections(gameBoard);
        // Associate the GameBoard with the match
        match.setGameboard(gameBoard);
        
        // Set the start time for the match; this could be the current time or the provided time
        /*if(startDate!=null)
            match.setStartDate(startDate);
        else
        */

        match.setStatusGame(StatusGame.NOT_STARTED);
        match.setResult(false); // Default result is false (not finished)
        match.setStartDate(null);
        match.setEndDate(null);
        match.setCurrentTurnPlayer(null);

        if(match.getUsers() == null) {
            match.setUsers(new ArrayList<User>());
            match.getUsers().add(creator);
        }
        else match.getUsers().clear(); // Clear existing users if any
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
                            .withUser(creator)
                            .withMatch(match)
                            .withUsername(username)
                            .withRopesInventory(new ArrayList<>())
                            .withNumberCarabiners(2)
                            .withPlayerState(PlayerActions.WAITING)
                            .withLobbyState(LobbyActions.NOT_READY)
                            .withCurrentHold(null)
                            .withSticked(false)
                            .withHasTakenRopeThisTurn(false)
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
                                    .withNumberCarabiners(0)
                                    .build();
            gameboard.getRopes().add(greenRope);
        }
        
        // Ropes Purple
        for(int i= 0; i<4 ; i++){
            Rope purpleRope = new ConcreteRopeBuilder()
                                    .withName("Purple Rope " + (i + 1))
                                    .withColor(Color.PURPLE)
                                    .withLength(i+1.5)
                                    .withNumberCarabiners(0)
                                    .build();
            
            gameboard.getRopes().add(purpleRope);
        }
        
        // Red Purple

        for(int i= 0; i<4 ; i++){
            Rope redRope = new ConcreteRopeBuilder()
                                    .withName("Red Rope " + (i + 1))
                                    .withColor(Color.RED)
                                    .withLength(i+1.5)
                                    .withNumberCarabiners(0)
                                    .build();
                                    
            gameboard.getRopes().add(redRope);
        }

        // Orange Purple

        for(int i= 0; i<4 ; i++){
            Rope orangeRope = new ConcreteRopeBuilder()
                                    .withName("Orange Rope " + (i + 1))
                                    .withColor(Color.ORANGE)
                                    .withLength(i+1.5)
                                    .withNumberCarabiners(0)
                                    .build();
            gameboard.getRopes().add(orangeRope);
        }

        // Blue Purple

        for(int i= 0; i<4 ; i++){
            Rope blueRope = new ConcreteRopeBuilder()
                                    .withName("Blue Rope " + (i + 1))
                                    .withColor(Color.BLUE)
                                    .withLength(i+1.5) 
                                    .withNumberCarabiners(0)
                                    .build();

            gameboard.getRopes().add(blueRope);
        }

        // Validación: Comprobar si hay 20 cuerdas
        if (gameboard.getRopes().size() != 20) {
            throw new IllegalStateException("El gameboard debe tener exactamente 20 cuerdas, pero tiene " + gameboard.getRopes().size());
        }

    }

    public void initializeSections(Gameboard gameboard) {
        boolean isValid = false;  // Controlar que las secciones sean válidas

        // Bucle que intentará crear las secciones hasta que no haya colores repetidos
        while (!isValid) {
            // Inicializar la lista de secciones
            if (gameboard.getSections() == null) {
                gameboard.setSections(new ArrayList<Section>());
            } else {
                gameboard.getSections().clear();  // Limpiar las secciones existentes
            }

            // Lista de 12 stages disponibles
            List<Stage> stageBuilders = new ArrayList<>();
            stageBuilders.add(new Stage1Builder().withName("Stage1").build());
            stageBuilders.add(new Stage2Builder().withName("Stage2").build());
            stageBuilders.add(new Stage3Builder().withName("Stage3").build());
            stageBuilders.add(new Stage4Builder().withName("Stage4").build());
            stageBuilders.add(new Stage5Builder().withName("Stage5").build());
            stageBuilders.add(new Stage6Builder().withName("Stage6").build());
            stageBuilders.add(new Stage7Builder().withName("Stage7").build());
            stageBuilders.add(new Stage8Builder().withName("Stage8").build());
            stageBuilders.add(new Stage9Builder().withName("Stage9").build());
            stageBuilders.add(new Stage10Builder().withName("Stage10").build());
            stageBuilders.add(new Stage11Builder().withName("Stage11").build());
            stageBuilders.add(new Stage12Builder().withName("Stage12").build());

            Random random = new Random();

            // Crear 3 secciones con Stages aleatorios
            for (int i = 0; i < 3; i++) {
                Section section = new Section();
                section.setLevel(i + 1);  // Establecemos el nivel de la sección

                // Elegir dos Stages aleatorios diferentes de la lista
                int randomStageIndex1 = random.nextInt(stageBuilders.size());  // Índice aleatorio para el Stage izquierdo
                Stage stageLeft = stageBuilders.remove(randomStageIndex1);  // Obtener y eliminar el Stage

                int randomStageIndex2 = random.nextInt(stageBuilders.size());  // Índice aleatorio para el Stage derecho
                Stage stageRight = stageBuilders.remove(randomStageIndex2);  // Obtener y eliminar el segundo Stage

                // Asignar el nivel de la sección a ambos Stages
                stageLeft.setLevel(section.getLevel());
                stageRight.setLevel(section.getLevel());

                section.setStageLeft(stageLeft);  // Asignar el Stage izquierdo
                section.setStageRight(stageRight);  // Asignar el Stage derecho

                gameboard.getSections().add(section);  // Añadir la sección al gameboard
            }

            // Verificar que el número de secciones sea al menos 3
            if (gameboard.getSections().size() < 3) {
                continue;  // Si no hay al menos 3 secciones, intentamos de nuevo
            }

            // Validar que no haya colores repetidos entre las secciones consecutivas
            isValid = validateColorsBetweenSections(gameboard);  // Si es válido, isValid se convierte en true
        }
    }


    // Validación de colores entre secciones consecutivas
    private boolean validateColorsBetweenSections(Gameboard gameboard) {
        List<Section> sections = gameboard.getSections();

        for (int i = 0; i < sections.size() - 1; i++) {
            Section current = sections.get(i);
            Section next = sections.get(i + 1);

            // Comprobar si los colores de topColors de la sección actual coinciden con bottomColors de la siguiente (StageLeft)
            // o si los bottomColors de la actual coinciden con los topColors de la siguiente
            if (hasColorConflict(current.getStageLeft(), next.getStageLeft())) {
                return false;  // Hay una coincidencia de colores entre el nivel actual y el siguiente en el StageLeft
            }

            // Comprobar si los colores de topColors de la sección actual coinciden con bottomColors de la siguiente (StageRight)
            // o si los bottomColors de la actual coinciden con los topColors de la siguiente
            if (hasColorConflict(current.getStageRight(), next.getStageRight())) {
                return false;  // Hay una coincidencia de colores entre el nivel actual y el siguiente en el StageRight
            }
        }

        return true;  // No hay coincidencias de colores, es válido
    }

    private boolean hasColorConflict(Stage current, Stage next) {
        return current.getTopColors().stream().anyMatch(next.getBottomColors()::contains)
            || current.getBottomColors().stream().anyMatch(next.getTopColors()::contains);
    }



    
}
