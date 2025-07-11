package es.us.dp1.lx_xy_24_25.Rocodromo.matches;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.StatusGame;
import es.us.dp1.lx_xy_24_25.Rocodromo.exceptions.ResourceNotFoundException;
import es.us.dp1.lx_xy_24_25.Rocodromo.gameboard.GameboardService;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.UserService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/matches")
public class MatchController {
    
    private final MatchService matchService;

    private final GameboardService gameboardService;

    private final UserService userService;




    @Autowired
    public MatchController( MatchService matchService,
            GameboardService gameboardService,
            UserService userService) {
        this.matchService = matchService;
        this.gameboardService = gameboardService;
        this.userService = userService;
    }

    @GetMapping()
    public List<Match> getMatches(@RequestParam(name="ownerId", required=false) Integer ownerId) {        
        User user=null;
        if(ownerId==null)
            user=userService.findCurrentUser();
        else if(ownerId>0)
            user=userService.findUser(ownerId);
        return matchService.getMatchesByCreator(user);
    }

    @GetMapping("/{id}")
    public Match getMatch(@PathVariable("id") Integer matchdId ) {
        Optional<Match> match=matchService.getMatchById2(matchdId);
        if(!match.isPresent())
            throw new ResourceNotFoundException("Unable to find match with ID:"+matchdId);
        return match.get();
    }




    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Match> createMatch(@RequestBody @Valid Match match) {
        
        User user=userService.findCurrentUser();
        if(user==null)
            throw new BadCredentialsException("We could not find the current user");
        
        match= matchService.initializeMatch(user, match.getName(), match.getCode(), match.getIsPublic());

        return new ResponseEntity<>(match, HttpStatus.CREATED);
    }


    @GetMapping("/code/{code}")
    public ResponseEntity<Match> getMatchByCode(@PathVariable("code") String code) {
        Match match = matchService.getMatchByCode(code);
        if (match == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        // Forzar la carga de usuarios si es una relación LAZY
        match.getPlayers().size(); // Esto inicializa la relación si es LAZY
        return ResponseEntity.ok(match);
    }



    @PutMapping("/start/{code}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<String> startMatch(@PathVariable("code") String code) {
        // Buscar el match por el código
        Match match = matchService.getMatchByCode(code);

        if (match == null) {
            throw new ResourceNotFoundException("Match not found with code: " + code);
        }

        // Cambiar el estado del match a PLAYING
        match.setStatusGame(StatusGame.NOT_STARTED);
        match.setStartDate(LocalDateTime.now()); // Establecer la hora de inicio
        matchService.save(match); // Guardar los cambios

        return ResponseEntity.ok("Match status updated to PLAYING");
    }



}
