package es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder;

import java.util.ArrayList;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.builder.ConcreteHoldBuilder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;

@BuilderPattern.ConcreteBuilder(participants = {Stage.class})
public class Stage2Builder extends AbstractStageBuilder {

    @Override
    public Stage build() {
        Stage stage = new Stage();
        stage.setName(name);
        stage.setLevel(level);
        initializeColors(stage); 
        initializeHoldsStage2(stage);
        return stage;
    }

    // Método para inicializar los colores automáticamente
    private void initializeColors(Stage stage) {
        // Inicializar bottomColors automáticamente
        stage.setBottomColors(new ArrayList<>());
        stage.getBottomColors().add(Color.ORANGE);
        stage.getBottomColors().add(Color.PURPLE);

        // Inicializar topColors automáticamente
        stage.setTopColors(new ArrayList<>());
        stage.getTopColors().add(Color.BLUE);
        stage.getTopColors().add(Color.RED);
    }


    // Método para inicializar los holds
    public void initializeHoldsStage2(Stage stage) {
        if (stage.getHolds() == null) {
            stage.setHolds(new ArrayList<>());
        }

        // Stage 2

        Hold hold1 = new ConcreteHoldBuilder()
                                .withName("Stage-2-Hold-1")
                                .withIsThereAPlayer(false)
                                .withPositionX(23.1)
                                .withPositionY(7.8)
                                .withHoldColor(Color.ORANGE)
                                .build();

        stage.getHolds().add(hold1);

        Hold hold2 = new ConcreteHoldBuilder()
                                .withName("Stage-2-Hold-2")
                                .withIsThereAPlayer(false)
                                .withIsThereAPlayer(null)
                                .withPositionX(7.7)
                                .withPositionY(25.2)
                                .withHoldColor(Color.ORANGE)
                                .build();

        stage.getHolds().add(hold2);

        Hold hold3 = new ConcreteHoldBuilder()
                                .withName("Stage-2-Hold-3")
                                .withIsThereAPlayer(false)
                                .withPositionX(48.8)
                                .withPositionY(28.0)
                                .withHoldColor(Color.PURPLE)
                                .build();

        stage.getHolds().add(hold3);

        Hold hold4 = new ConcreteHoldBuilder()
                                .withName("Stage-2-Hold-4")
                                .withIsThereAPlayer(false)
                                .withPositionX(27.4)
                                .withPositionY(41.1)
                                .withHoldColor(Color.BLUE)
                                .build();

        stage.getHolds().add(hold4);

        Hold hold5 = new ConcreteHoldBuilder()
                                .withName("Stage-2-Hold-5")
                                .withIsThereAPlayer(false)
                                .withPositionX(63.4)
                                .withPositionY(46.6)
                                .withHoldColor(Color.PURPLE)
                                .build();

        stage.getHolds().add(hold5);

        Hold hold6 = new ConcreteHoldBuilder()
                                .withName("Stage-2-Hold-6")
                                .withIsThereAPlayer(false)
                                .withPositionX(42.8)
                                .withPositionY(60.6)
                                .withHoldColor(Color.RED)
                                .build();

        stage.getHolds().add(hold6);

        Hold hold7 = new ConcreteHoldBuilder()
                                .withName("Stage-2-Hold-7")
                                .withIsThereAPlayer(false)
                                .withPositionX(13.5)
                                .withPositionY(64.6)
                                .withHoldColor(Color.BLUE)
                                .build();

        stage.getHolds().add(hold7);
    }





    
}
