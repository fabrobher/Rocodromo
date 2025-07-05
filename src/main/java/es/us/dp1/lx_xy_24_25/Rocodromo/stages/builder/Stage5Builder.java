package es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder;

import java.util.ArrayList;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.builder.ConcreteHoldBuilder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;

@BuilderPattern.ConcreteBuilder(participants = {Stage.class})
public class Stage5Builder extends AbstractStageBuilder {

    @Override
    public Stage build() {
        Stage stage = new Stage();
        stage.setName(name);
        stage.setLevel(level);
        initializeColors(stage); 
        initializeHoldsStage5(stage);
        return stage;
    }

    // Método para inicializar los colores automáticamente
    private void initializeColors(Stage stage) {
        // Inicializar bottomColors automáticamente
        stage.setBottomColors(new ArrayList<>());
        stage.getBottomColors().add(Color.ORANGE);
        stage.getBottomColors().add(Color.RED);
        stage.getBottomColors().add(Color.PURPLE);


        // Inicializar topColors automáticamente
        stage.setTopColors(new ArrayList<>());
        stage.getTopColors().add(Color.BLUE);
        stage.getTopColors().add(Color.PURPLE);
    }


    public void initializeHoldsStage5(Stage stage) {
        if (stage.getHolds() == null) {
            stage.setHolds(new ArrayList<>());
        }

        // Stage 5

        Hold hold1 = new ConcreteHoldBuilder()
                                .withName("Stage-5-Hold-1")
                                .withIsTargetHold(false)
                                .withIsThereAPlayer(false)
                                .withPositionX(1.0)
                                .withPositionY(5.0)
                                .withHoldColor(Color.RED)
                                .build();

        stage.getHolds().add(hold1);

        Hold hold2 = new ConcreteHoldBuilder()
                                .withName("Stage-5-Hold-2")
                                .withIsTargetHold(false)
                                .withIsThereAPlayer(false)
                                .withPositionX(2.0)
                                .withPositionY(5.0)
                                .withHoldColor(Color.PURPLE)
                                .build();

        stage.getHolds().add(hold2);

        Hold hold3 = new ConcreteHoldBuilder()
                                .withName("Stage-5-Hold-3")
                                .withIsTargetHold(false)
                                .withIsThereAPlayer(false)
                                .withPositionX(3.0)
                                .withPositionY(5.0)
                                .withHoldColor(Color.ORANGE)
                                .build();

        stage.getHolds().add(hold3);

        Hold hold4 = new ConcreteHoldBuilder()
                                .withName("Stage-5-Hold-4")
                                .withIsTargetHold(false)
                                .withIsThereAPlayer(false)
                                .withPositionX(4.0)
                                .withPositionY(5.0)
                                .withHoldColor(Color.PURPLE)
                                .build();

        stage.getHolds().add(hold4);

        Hold hold5 = new ConcreteHoldBuilder()
                                .withName("Stage-5-Hold-5")
                                .withIsTargetHold(false)
                                .withIsThereAPlayer(false)
                                .withPositionX(5.0)
                                .withPositionY(5.0)
                                .withHoldColor(Color.RED)
                                .build();

        stage.getHolds().add(hold5);

        Hold hold6 = new ConcreteHoldBuilder()
                                .withName("Stage-5-Hold-6")
                                .withIsTargetHold(false)
                                .withIsThereAPlayer(false)
                                .withPositionX(6.0)
                                .withPositionY(5.0)
                                .withHoldColor(Color.BLUE)
                                .build();

        stage.getHolds().add(hold6);

        Hold hold7 = new ConcreteHoldBuilder()
                                .withName("Stage-5-Hold-7")
                                .withIsTargetHold(false)
                                .withIsThereAPlayer(false)
                                .withPositionX(7.0)
                                .withPositionY(5.0)
                                .withHoldColor(Color.BLUE)
                                .build();

        stage.getHolds().add(hold7);
    }





    
}
