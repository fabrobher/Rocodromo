package es.us.dp1.lx_xy_24_25.Rocodromo.auth.payload.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignupRequest {
	
	// User
	@NotBlank
	private String username;
	
	@NotBlank
	private String authority;

	@NotBlank
	private String password;

	@NotBlank
	private String email;

	@Column(unique = true, name = "phone")
    Integer number;
	
	//Both
	@NotBlank
	private String firstName;
	
	@NotBlank
	private String lastName;
		
	/* 
	//Owner
	private String city;
	private String address;
	private String telephone;

	*/
}
