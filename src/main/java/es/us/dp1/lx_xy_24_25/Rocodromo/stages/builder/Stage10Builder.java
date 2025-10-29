package es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder;

import java.util.ArrayList;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.builder.ConcreteHoldBuilder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;

@BuilderPattern.ConcreteBuilder(participants = {Stage.class})
public class Stage10Builder extends AbstractStageBuilder {

    @Override
    public Stage build() {
        Stage stage = new Stage();
        stage.setName(name);
        stage.setLevel(level);
        initializeColors(stage); 
        initializeHoldsStage10(stage);
        return stage;
    }

    // Método para inicializar los colores automáticamente
    private void initializeColors(Stage stage) {
        // Inicializar bottomColors automáticamente
        stage.setBottomColors(new ArrayList<>());
        stage.getBottomColors().add(Color.RED);
        stage.getBottomColors().add(Color.BLUE);

        // Inicializar topColors automáticamente
        stage.setTopColors(new ArrayList<>());
        stage.getTopColors().add(Color.GREEN);
        stage.getTopColors().add(Color.ORANGE);
    }

    
    public void initializeHoldsStage10(Stage stage) {
        if (stage.getHolds() == null) {
            stage.setHolds(new ArrayList<>());
        }

        // Stage 10

        Hold hold1 = new ConcreteHoldBuilder()
                                .withName("S10-Hold1-Blue")
                                .withIsThereAPlayer(false)
                                .withPositionX(6.9)
                                .withPositionY(6.8)
                                .withHoldColor(Color.BLUE)
                                .build();

                                hold1.setStage(stage);
        stage.getHolds().add(hold1);

        Hold hold2 = new ConcreteHoldBuilder()
                                .withName("S10-Hold2-Red")
                                .withIsThereAPlayer(false)
                                .withPositionX(42.1)
                                .withPositionY(10.9)
                                .withHoldColor(Color.RED)
                                .build();

        hold2.setStage(stage);
        stage.getHolds().add(hold2);

        Hold hold3 = new ConcreteHoldBuilder()
                                .withName("S10-Hold3-Red")
                                .withIsThereAPlayer(false)
                                .withPositionX(65.5)
                                .withPositionY(24.1)
                                .withHoldColor(Color.RED)
                                .build();

        hold3.setStage(stage);
        stage.getHolds().add(hold3);

        Hold hold4 = new ConcreteHoldBuilder()
                                .withName("S10-Hold4-Blue")
                                .withIsThereAPlayer(false)
                                .withPositionX(25.9)
                                .withPositionY(27.8)
                                .withHoldColor(Color.BLUE)
                                .build();

        hold4.setStage(stage);
        stage.getHolds().add(hold4);

        Hold hold5 = new ConcreteHoldBuilder()
                                .withName("S10-Hold5-Orange")
                                .withIsThereAPlayer(false)
                                .withPositionX(46.4)
                                .withPositionY(44.6)
                                .withHoldColor(Color.ORANGE)
                                .build();

        hold5.setStage(stage);
        stage.getHolds().add(hold5);

        Hold hold6 = new ConcreteHoldBuilder()
                                .withName("S10-Hold6-Green")
                                .withIsThereAPlayer(false)
                                .withPositionX(11.2)
                                .withPositionY(58.9)
                                .withHoldColor(Color.GREEN)
                                .build();

        hold6.setStage(stage);
        stage.getHolds().add(hold6);

        Hold hold7 = new ConcreteHoldBuilder()
                                .withName("S10-Hold7-Orange")
                                .withIsThereAPlayer(false)
                                .withPositionX(60.2)
                                .withPositionY(64.5)
                                .withHoldColor(Color.ORANGE)
                                .build();

        hold7.setStage(stage);
        stage.getHolds().add(hold7);
    }



    
}
