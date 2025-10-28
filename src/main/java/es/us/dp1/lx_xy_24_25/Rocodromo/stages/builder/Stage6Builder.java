package es.us.dp1.lx_xy_24_25.Rocodromo.stages.builder;

import java.util.ArrayList;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.Color;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.builder.ConcreteHoldBuilder;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;

@BuilderPattern.ConcreteBuilder(participants = {Stage.class})
public class Stage6Builder extends AbstractStageBuilder {

    @Override
    public Stage build() {
        Stage stage = new Stage();
        stage.setName(name);
        stage.setLevel(level);
        initializeColors(stage); 
        initializeHoldsStage6(stage);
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
        stage.getTopColors().add(Color.GREEN);
        stage.getTopColors().add(Color.ORANGE);
    }

    public void initializeHoldsStage6(Stage stage) {
        if (stage.getHolds() == null) {
            stage.setHolds(new ArrayList<>());
        }

        // Stage 6

        Hold hold1 = new ConcreteHoldBuilder()
                                .withName("S6-Hold1-Red")
                                .withIsThereAPlayer(false)
                                .withPositionX(26.8)
                                .withPositionY(7.1)
                                .withHoldColor(Color.RED)
                                .build();

        hold1.setStage(stage);
        stage.getHolds().add(hold1);

        Hold hold2 = new ConcreteHoldBuilder()
                                .withName("S6-Hold2-Orange")
                                .withIsThereAPlayer(false)
                                .withPositionX(59.1)
                                .withPositionY(10.8)
                                .withHoldColor(Color.ORANGE)
                                .build();

        hold2.setStage(stage);
        stage.getHolds().add(hold2);

        Hold hold3 = new ConcreteHoldBuilder()
                                .withName("S6-Hold3-Red")
                                .withIsThereAPlayer(false)
                                .withPositionX(6.3)
                                .withPositionY(26.3)
                                .withHoldColor(Color.RED)
                                .build();

        hold3.setStage(stage);
        stage.getHolds().add(hold3);

        Hold hold4 = new ConcreteHoldBuilder()
                                .withName("S6-Hold4-Orange")
                                .withIsThereAPlayer(false)
                                .withPositionX(65.2)
                                .withPositionY(34.0)
                                .withHoldColor(Color.ORANGE)
                                .build();

        hold4.setStage(stage);
        stage.getHolds().add(hold4);

        Hold hold5 = new ConcreteHoldBuilder()
                                .withName("S6-Hold5-Purple")
                                .withIsThereAPlayer(false)
                                .withPositionX(42.8)
                                .withPositionY(44.2)
                                .withHoldColor(Color.PURPLE)
                                .build();

        hold5.setStage(stage);
        stage.getHolds().add(hold5);

        Hold hold6 = new ConcreteHoldBuilder()
                                .withName("S6-Hold6-Green")
                                .withIsThereAPlayer(false)
                                .withPositionX(10.0)
                                .withPositionY(61.9)
                                .withHoldColor(Color.GREEN)
                                .build();

        hold6.setStage(stage);  
        stage.getHolds().add(hold6);

        Hold hold7 = new ConcreteHoldBuilder()
                                .withName("S6-Hold7-Green")
                                .withIsThereAPlayer(false)
                                .withPositionX(47.0)
                                .withPositionY(65.5)
                                .withHoldColor(Color.GREEN)
                                .build();
                                
        hold7.setStage(stage);
        stage.getHolds().add(hold7);
    }





    
}
