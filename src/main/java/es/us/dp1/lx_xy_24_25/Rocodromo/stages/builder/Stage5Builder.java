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
                                .withName("S5-Hold1-Red")
                                .withIsThereAPlayer(false)
                                .withPositionX(26.8)
                                .withPositionY(7.1)
                                .withHoldColor(Color.RED)
                                .build();

        hold1.setStage(stage);
        stage.getHolds().add(hold1);

        Hold hold2 = new ConcreteHoldBuilder()
                                .withName("S5-Hold2-Purple")
                                .withIsThereAPlayer(false)
                                .withPositionX(59.1)
                                .withPositionY(10.8)
                                .withHoldColor(Color.PURPLE)
                                .build();

        hold2.setStage(stage);
        stage.getHolds().add(hold2);

        Hold hold3 = new ConcreteHoldBuilder()
                                .withName("S5-Hold3-Orange")
                                .withIsThereAPlayer(false)
                                .withPositionX(6.3)
                                .withPositionY(26.3)
                                .withHoldColor(Color.ORANGE)
                                .build();

        hold3.setStage(stage);
        stage.getHolds().add(hold3);

        Hold hold4 = new ConcreteHoldBuilder()
                                .withName("S5-Hold4-Purple")
                                .withIsThereAPlayer(false)
                                .withPositionX(65.2)
                                .withPositionY(34.0)
                                .withHoldColor(Color.PURPLE)
                                .build();

        hold4.setStage(stage);
        stage.getHolds().add(hold4);

        Hold hold5 = new ConcreteHoldBuilder()
                                .withName("S5-Hold5-Red")
                                .withIsThereAPlayer(false)
                                .withPositionX(42.8)
                                .withPositionY(44.2)
                                .withHoldColor(Color.RED)
                                .build();

        hold5.setStage(stage);
        stage.getHolds().add(hold5);

        Hold hold6 = new ConcreteHoldBuilder()
                                .withName("S5-Hold6-Blue")
                                .withIsThereAPlayer(false)
                                .withPositionX(10.0)
                                .withPositionY(61.9)
                                .withHoldColor(Color.BLUE)
                                .build();

        hold6.setStage(stage);
        stage.getHolds().add(hold6);

        Hold hold7 = new ConcreteHoldBuilder()
                                .withName("S5-Hold7-Blue")
                                .withIsThereAPlayer(false)
                                .withPositionX(47.0)
                                .withPositionY(65.5)
                                .withHoldColor(Color.BLUE)
                                .build();
                                
        hold7.setStage(stage);
        stage.getHolds().add(hold7);
    }





    
}
