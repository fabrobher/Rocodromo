package es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder;

import java.util.ArrayList;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.builder.ConcreteHoldBuilder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;

@BuilderPattern.ConcreteBuilder(participants = {Stage.class})
public class Stage12Builder extends AbstractStageBuilder {

    @Override
    public Stage build() {
        Stage stage = new Stage();
        stage.setName(name);
        stage.setLevel(level);
        initializeColors(stage); 
        initializeHoldsStage12(stage);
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
        stage.getTopColors().add(Color.PURPLE);
        stage.getTopColors().add(Color.BLUE);
    }

    public void initializeHoldsStage12(Stage stage) {
        if (stage.getHolds() == null) {
            stage.setHolds(new ArrayList<>());
        }

        // Stage 12

        Hold hold1 = new ConcreteHoldBuilder()
                                .withName("Stage-12-Hold-1")
                                .withIsThereAPlayer(false)
                                .withPositionX(64.5)
                                .withPositionY(6.7)
                                .withHoldColor(Color.ORANGE)
                                .build();

        stage.getHolds().add(hold1);

        Hold hold2 = new ConcreteHoldBuilder()
                                .withName("Stage-12-Hold-2")
                                .withIsThereAPlayer(false)
                                .withPositionX(29.3)
                                .withPositionY(10.7)
                                .withHoldColor(Color.ORANGE)
                                .build();

        stage.getHolds().add(hold2);

        Hold hold3 = new ConcreteHoldBuilder()
                                .withName("Stage-12-Hold-3")
                                .withIsThereAPlayer(false)
                                .withPositionX(5.9)
                                .withPositionY(23.9)
                                .withHoldColor(Color.RED)
                                .build();

        stage.getHolds().add(hold3);

        Hold hold4 = new ConcreteHoldBuilder()
                                .withName("Stage-12-Hold-4")
                                .withIsThereAPlayer(false)
                                .withPositionX(45.4)
                                .withPositionY(27.7)
                                .withHoldColor(Color.RED)
                                .build();

        stage.getHolds().add(hold4);

        Hold hold5 = new ConcreteHoldBuilder()
                                .withName("Stage-12-Hold-5")
                                .withIsThereAPlayer(false)
                                .withPositionX(24.9)
                                .withPositionY(44.4)
                                .withHoldColor(Color.PURPLE)
                                .build();

        stage.getHolds().add(hold5);

        Hold hold6 = new ConcreteHoldBuilder()
                                .withName("Stage-12-Hold-6")
                                .withIsThereAPlayer(false)
                                .withPositionX(60.1)
                                .withPositionY(58.8)
                                .withHoldColor(Color.BLUE)
                                .build();

        stage.getHolds().add(hold6);

        Hold hold7 = new ConcreteHoldBuilder()
                                .withName("Stage-12-Hold-7")
                                .withIsThereAPlayer(false)
                                .withPositionX(11.1)
                                .withPositionY(64.3)
                                .withHoldColor(Color.PURPLE)
                                .build();

        stage.getHolds().add(hold7);
    }





    
}
