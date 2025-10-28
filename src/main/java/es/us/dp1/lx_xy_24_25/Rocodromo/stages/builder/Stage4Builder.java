package es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder;

import java.util.ArrayList;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.builder.ConcreteHoldBuilder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;

@BuilderPattern.ConcreteBuilder(participants = {Stage.class})
public class Stage4Builder extends AbstractStageBuilder {

    @Override
    public Stage build() {
        Stage stage = new Stage();
        stage.setName(name);
        stage.setLevel(level);
        initializeColors(stage); 
        initializeHoldsStage4(stage);
        return stage;
    }

    // Método para inicializar los colores automáticamente
    private void initializeColors(Stage stage) {
        // Inicializar bottomColors automáticamente
        stage.setBottomColors(new ArrayList<>());
        stage.getBottomColors().add(Color.RED);
        stage.getBottomColors().add(Color.ORANGE);

        // Inicializar topColors automáticamente
        stage.setTopColors(new ArrayList<>());
        stage.getTopColors().add(Color.BLUE);
        stage.getTopColors().add(Color.GREEN);
    }

    public void initializeHoldsStage4(Stage stage) {
        if (stage.getHolds() == null) {
            stage.setHolds(new ArrayList<>());
        }

        // Stage 4

        Hold hold1 = new ConcreteHoldBuilder()
                                .withName("S4-Hold1-Red")
                                .withIsThereAPlayer(false)
                                .withPositionX(47.7)
                                .withPositionY(7.3)
                                .withHoldColor(Color.RED)
                                .build();

        hold1.setStage(stage);
        stage.getHolds().add(hold1);

        Hold hold2 = new ConcreteHoldBuilder()
                                .withName("S4-Hold2-Orange")
                                .withIsThereAPlayer(false)
                                .withPositionX(63.1)
                                .withPositionY(24.7)
                                .withHoldColor(Color.ORANGE)
                                .build();

        hold2.setStage(stage);
        stage.getHolds().add(hold2);

        Hold hold3 = new ConcreteHoldBuilder()
                                .withName("S4-Hold3-Blue")
                                .withIsThereAPlayer(false)
                                .withPositionX(21.9)
                                .withPositionY(27.6)
                                .withHoldColor(Color.BLUE)
                                .build();

        hold3.setStage(stage);
        stage.getHolds().add(hold3);

        Hold hold4 = new ConcreteHoldBuilder()
                                .withName("S4-Hold4-Green")
                                .withIsThereAPlayer(false)
                                .withPositionX(43.3)
                                .withPositionY(40.5)
                                .withHoldColor(Color.GREEN)
                                .build();

        hold4.setStage(stage);
        stage.getHolds().add(hold4);

        Hold hold5 = new ConcreteHoldBuilder()
                                .withName("S4-Hold5-Red")
                                .withIsThereAPlayer(false)
                                .withPositionX(7.4)
                                .withPositionY(46.1)
                                .withHoldColor(Color.RED)
                                .build();

        hold5.setStage(stage);
        stage.getHolds().add(hold5);

        Hold hold6 = new ConcreteHoldBuilder()
                                .withName("S4-Hold6-Blue")
                                .withIsThereAPlayer(false)
                                .withPositionX(28.0)
                                .withPositionY(60.1)
                                .withHoldColor(Color.BLUE)
                                .build();

        hold6.setStage(stage);
        stage.getHolds().add(hold6);

        Hold hold7 = new ConcreteHoldBuilder()
                                .withName("S4-Hold7-Green")
                                .withIsThereAPlayer(false)
                                .withPositionX(57.2)
                                .withPositionY(64.1)
                                .withHoldColor(Color.GREEN)
                                .build();

        hold7.setStage(stage);
        stage.getHolds().add(hold7);
    }





    
}
