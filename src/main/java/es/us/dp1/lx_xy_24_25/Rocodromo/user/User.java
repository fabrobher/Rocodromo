package es.us.dp1.lx_xy_24_25.Rocodromo.user;

import java.util.List;

import es.us.dp1.lx_xy_24_25.Rocodromo.carabiners.Carabiner;
import es.us.dp1.lx_xy_24_25.Rocodromo.enums.PlayerActions;
import es.us.dp1.lx_xy_24_25.Rocodromo.holds.Hold;
import es.us.dp1.lx_xy_24_25.Rocodromo.model.BaseEntity;
import es.us.dp1.lx_xy_24_25.Rocodromo.ropes.Rope;
import jakarta.persistence.Column;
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
@Table(name = "appusers")
public class User extends BaseEntity {

	@Column(unique = true)
	String username;

	String password;

	@Column(unique = true)
    String email;

    @Column(unique = true, name = "phone")
    Integer number;


	@OneToMany
	List<Rope> ropesInventory;

	@OneToMany
	List<Carabiner> carabiners;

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


	

	@NotNull
	@ManyToOne(optional = false)
	@JoinColumn(name = "authority")
	Authorities authority;


	public Boolean hasAuthority(String auth) {
		return authority.getAuthority().equals(auth);
	}

	public Boolean hasAnyAuthority(String... authorities) {
		Boolean cond = false;
		for (String auth : authorities) {
			if (auth.equals(authority.getAuthority()))
				cond = true;
		}
		return cond;
	}

	// Se usa este atributo derivado para saber si el usuario tiene el inventario de cuerdas lleno
	public boolean hasFullRopeInventory() {
    	return ropesInventory.size() == 3;
	}

	

}
