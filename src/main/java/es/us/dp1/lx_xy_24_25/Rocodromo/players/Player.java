package es.us.dp1.lx_xy_24_25.Rocodromo.players;

import java.util.List;

import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.model.BaseEntity;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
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
public class Player extends BaseEntity {

	@Column(unique = true)
	String username;

	@OneToMany
	List<Rope> ropesInventory;

	Integer numbercarabiners;

	@Valid
    @Enumerated(EnumType.STRING)
    PlayerActions playerState;

	// Modelo bidireccional con Hold
	@OneToOne
	@JoinColumn(name = "current_hold", unique = true)
	private Hold currentHold;


	// El juego empieza a finalizar cuando el usuario decide plantarse('TO STICK') en un Hol
	@NotNull
	Boolean isSticked;

	// Se usa este atributo derivado para saber si el usuario tiene el inventario de cuerdas lleno
	public boolean hasFullRopeInventory() {
    	return ropesInventory.size() == 3;
	}

	

}
