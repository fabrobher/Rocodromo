package es.us.dp1.lx_xy_24_25.Rocodromo.player;

import static org.assertj.core.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.stages.Stage;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;

class PlayerTest {

    @Test
    void hasFullRopeInventory_trueWhenThreeRopes() {
        Player p = new Player();
        List<Rope> ropes = new ArrayList<>();
        ropes.add(null);
        ropes.add(null);
        ropes.add(null);
        p.setRopesInventory(ropes);

        assertThat(p.hasFullRopeInventory()).isTrue();
    }

    @Test
    void hasFullRopeInventory_falseWhenLessThanThree() {
        Player p = new Player();
        List<Rope> ropes = new ArrayList<>();
        ropes.add(null);
        ropes.add(null);
        p.setRopesInventory(ropes);

        assertThat(p.hasFullRopeInventory()).isFalse();
    }

    @Test
    void isActive_trueForClimbingOrPreparing_falseOtherwise() {
        Player p = new Player();

        p.setPlayerState(PlayerActions.CLIMBING);
        assertThat(p.isActive()).isTrue();

        p.setPlayerState(PlayerActions.PREPARING);
        assertThat(p.isActive()).isTrue();

        // choose any other enum value (assumes enum has OTHER or similar - fallback to null check)
        p.setPlayerState(null);
        assertThat(p.isActive()).isFalse();
    }

    @Test
    void isOnLevel3_trueWhenCurrentHoldStageLevelIs3_falseOtherwise() {
        Player p = new Player();

        // case: null currentHold -> false
        p.setCurrentHold(null);
        assertThat(p.isOnLevel3()).isFalse();

        // case: hold with null stage -> false
        Hold h1 = new Hold();
        h1.setStage(null);
        p.setCurrentHold(h1);
        assertThat(p.isOnLevel3()).isFalse();

        // case: stage level != 3 -> false
        Stage s2 = new Stage();
        s2.setLevel(2);
        Hold h2 = new Hold();
        h2.setStage(s2);
        p.setCurrentHold(h2);
        assertThat(p.isOnLevel3()).isFalse();

        // case: stage level == 3 -> true
        Stage s3 = new Stage();
        s3.setLevel(3);
        Hold h3 = new Hold();
        h3.setStage(s3);
        p.setCurrentHold(h3);
        assertThat(p.isOnLevel3()).isTrue();
    }
}