package es.us.dp1.lx_xy_24_25.Rocodromo.matches.builder;

import java.time.LocalDateTime;
import java.util.List;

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
    protected List<String> winners;
    protected Player currentTurnPlayer;
    protected boolean isFinalRound;
    protected Integer turnsToEnd;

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
    public MatchBuilder withWinners(List<String> winners) {
        this.winners = winners;
        return this;
    }

    @Override
    public MatchBuilder withCurrentPayerTurn(Player currentTurnPlayer) {
        this.currentTurnPlayer = currentTurnPlayer;
        return this;
    }

    @Override
    public MatchBuilder withIsFinalRound(boolean isFinalRound) {
        this.isFinalRound = isFinalRound;
        return this;
    }

    @Override
    public MatchBuilder withTurnsToEnd(Integer turnsToEnd) {
        this.turnsToEnd = turnsToEnd;
        return this;
    }

    
    

    
    
    

    
}
