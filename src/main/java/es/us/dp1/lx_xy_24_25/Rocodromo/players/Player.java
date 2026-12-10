package es.us.dp1.lx_xy_24_25.Rocodromo.players;

import java.util.List;

import org.jpatterns.gof.BuilderPattern;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.LobbyActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.Match;
import es.us.dp1.lx_xy_24_25.Rocodromo.model.BaseEntity;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import es.us.dp1.lx_xy_24_25.Rocodromo.user.User;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "players")
@BuilderPattern.Product // Indica que esta clase es un producto del patrón de diseño Builder
public class Player extends BaseEntity {

	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false) // Relación con User, un Player pertenece a un User
	@JsonBackReference("user-player") // Evita la recursividad infinita al serializar/deserializar
	User user;

	String username;

	@OneToMany(cascade = CascadeType.PERSIST) // Al guardar un Player, también se guarden automáticamente las cuerdas asociadas.
	List<Rope> ropesInventory;

	// Número de mosquetones
	Integer numberCarabiners;


	// Enum para controlar el estado del jugador en la PARTIDA
	@Valid
    @Enumerated(EnumType.STRING)
    PlayerActions playerState;

	// Enum para controlar el estado del jugador en el LOBBY
	@Valid
	@Enumerated(EnumType.STRING)
	LobbyActions lobbyState;


	// Número de turnos que el jugador ha hecho en la partida.
	Integer numberTurns;

	private Integer climbsThisTurn = 0;

	public Integer getClimbsThisTurn() {
		return climbsThisTurn == null ? 0 : climbsThisTurn;
	}

	// Número total de errores cometidos por turno.
	Integer totalErrors;


	// Modelo bidireccional con Hold
	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "current_hold", unique = true)
	@JsonManagedReference("hold-player")  //  Evita recursión al serializar Player
	private Hold currentHold;

	// booleano para saber si el jugador acaba de empezar la partida y ha cruzado la linea de inicio
	// Así puede el juego controlar que se mueva a los holds del primer nivel
	@NotNull
	boolean isStartLineCrossed;

	// El juego empieza a finalizar cuando el usuario decide plantarse('TO STICK') en un Hold
	@NotNull
	boolean isSticked;

	//Booleano para saber si se han cogifo cuerdas este turno
	@NotNull
	boolean hasTakenRopeThisTurn;

	
	// Se usa este atributo derivado para saber si el usuario tiene el inventario de cuerdas lleno
	public boolean hasFullRopeInventory() {
		return ropesInventory != null && ropesInventory.size() >= 3;
	}

	// Se usa este atributo derivado para saber si el jugador es su turno actual
	public boolean isActive(){
		return playerState == PlayerActions.CLIMBING || playerState == PlayerActions.PREPARING;
	}

	@ManyToOne
	@JoinColumn(name = "match_id", nullable = false)
	@JsonBackReference("match-player")
	private Match match;

	// helper para saber si está en nivel 3
	@JsonIgnore
	public boolean isOnLevel3() {
		return this.currentHold != null
			&& this.currentHold.getStage() != null
			&& this.currentHold.getStage().getLevel() == 3;
	}

}
