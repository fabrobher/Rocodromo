package es.us.dp1.lx_xy_24_25.Rocodromo.gameboard;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/gameboards")
public class GameboardController {

    private final GameboardService gameboardService;

    public GameboardController(GameboardService gameboardService) {
        this.gameboardService = gameboardService;
    }
}
