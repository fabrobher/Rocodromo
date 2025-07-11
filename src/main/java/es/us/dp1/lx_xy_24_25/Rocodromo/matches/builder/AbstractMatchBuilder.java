package es.us.dp1.lx_xy_24_25.Rocodromo.matches.builder;

import java.time.LocalDateTime;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.StatusGame;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.Player;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;

public abstract class AbstractMatchBuilder implements MatchBuilder {    
    protected User creator;
    protected String name;
    protected LocalDateTime startDate;
    protected String code;
    protected Boolean isPublic;
    protected StatusGame status;
    protected Boolean result;
    protected Player currentTurnPlayer;

   @Override
    public MatchBuilder withCreator(User creator) {
        this.creator = creator;
        return this;
    }

    @Override
    public MatchBuilder withStart(LocalDateTime startDate) {
        this.startDate = startDate;
        return this;
    }

    @Override
    public MatchBuilder withName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public MatchBuilder withCode(String code) {
        this.code = code;
        return this;
    }

    @Override
    public MatchBuilder withPublic(Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }


    @Override
    public MatchBuilder withStatus(StatusGame status) {
        this.status = status;
        return this;
    }

    @Override
    public MatchBuilder withResult(Boolean result) {
        this.result = result;
        return this;
    }

    @Override
    public MatchBuilder withCurrentPayerTurn(Player currentTurnPlayer) {
        this.currentTurnPlayer = currentTurnPlayer;
        return this;
    }

    
    

    
    
    

    
}
