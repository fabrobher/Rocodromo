package es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder;

import java.util.ArrayList;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.builder.ConcreteHoldBuilder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;

@BuilderPattern.ConcreteBuilder(participants = {Stage.class})
public class Stage8Builder extends AbstractStageBuilder {

    @Override
    public Stage build() {
        Stage stage = new Stage();
        stage.setName(name);
        stage.setLevel(level);
        initializeColors(stage); 
        initializeHoldsStage8(stage);
        return stage;
    }

    // Método para inicializar los colores automáticamente
    private void initializeColors(Stage stage) {
        // Inicializar bottomColors automáticamente
        stage.setBottomColors(new ArrayList<>());
        stage.getBottomColors().add(Color.BLUE);
        stage.getBottomColors().add(Color.GREEN);

        // Inicializar topColors automáticamente
        stage.setTopColors(new ArrayList<>());
        stage.getTopColors().add(Color.ORANGE);
        stage.getTopColors().add(Color.RED);
    }

    public void initializeHoldsStage8(Stage stage) {
        if (stage.getHolds() == null) {
            stage.setHolds(new ArrayList<>());
        }

        // Stage 8

        Hold hold1 = new ConcreteHoldBuilder()
                                .withName("S8-Hold1-Green")
                                .withIsThereAPlayer(false)
                                .withPositionX(45.4)
                                .withPositionY(6.7)
                                .withHoldColor(Color.GREEN)
                                .build();

        hold1.setStage(stage);
        stage.getHolds().add(hold1);

        Hold hold2 = new ConcreteHoldBuilder()
                                .withName("S8-Hold2-Blue")
                                .withIsThereAPlayer(false)
                                .withPositionX(12.8)
                                .withPositionY(45.2)
                                .withHoldColor(Color.BLUE)
                                .build();

        hold2.setStage(stage);
        stage.getHolds().add(hold2);

        Hold hold3 = new ConcreteHoldBuilder()
                                .withName("S8-Hold3-Green")
                                .withIsThereAPlayer(false)
                                .withPositionX(65.6)
                                .withPositionY(25.9)
                                .withHoldColor(Color.GREEN)
                                .build();

        hold3.setStage(stage);
        stage.getHolds().add(hold3);

        Hold hold4 = new ConcreteHoldBuilder()
                                .withName("S8-Hold4-Orange")
                                .withIsThereAPlayer(false)
                                .withPositionX(6.8)
                                .withPositionY(32.7)
                                .withHoldColor(Color.ORANGE)
                                .build();

        hold4.setStage(stage);
        stage.getHolds().add(hold4);

        Hold hold5 = new ConcreteHoldBuilder()
                                .withName("S8-Hold5-Red")
                                .withIsThereAPlayer(false)
                                .withPositionX(29.2)
                                .withPositionY(42.9)
                                .withHoldColor(Color.RED)
                                .build();

        hold5.setStage(stage);
        stage.getHolds().add(hold5);

        Hold hold6 = new ConcreteHoldBuilder()
                                .withName("S8-Hold6-Red")
                                .withIsThereAPlayer(false)
                                .withPositionX(62.3)
                                .withPositionY(61.4)
                                .withHoldColor(Color.RED)
                                .build();

        hold6.setStage(stage);
        stage.getHolds().add(hold6);

        Hold hold7 = new ConcreteHoldBuilder()
                                .withName("S8-Hold7-Orange")
                                .withIsThereAPlayer(false)
                                .withPositionX(24.9)
                                .withPositionY(64.2)
                                .withHoldColor(Color.ORANGE)
                                .build();

        hold7.setStage(stage);  
        stage.getHolds().add(hold7);
    }




    
}
