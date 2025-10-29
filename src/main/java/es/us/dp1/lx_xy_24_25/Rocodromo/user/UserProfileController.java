package es.us.dp1.lx_xy_24_25.Rocodromo.user;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.lx_xy_24_25.Rocodromo.auth.payload.response.MessageResponse;
import es.us.dp1.lx_xy_24_25.Rocodromo.configuration.services.UserDetailsImpl;
import es.us.dp1.lx_xy_24_25.Rocodromo.exceptions.AccessDeniedException;
import es.us.dp1.lx_xy_24_25.Rocodromo.util.RestPreconditions;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/profile")
public class UserProfileController {


	private final UserService userService;

	@Autowired
	public UserProfileController(UserService userService) {
		this.userService = userService;
	}

    
	@GetMapping(value = "{id}")
	public ResponseEntity<User> findById(@PathVariable("id") Integer id) {
		return new ResponseEntity<>(userService.findUser(id), HttpStatus.OK);
	}

    

    @GetMapping
    public ResponseEntity<MessageResponse> getCurrentUser(Principal principal) {
        String currentUserInfo = "---";
        UsernamePasswordAuthenticationToken principalToken;
        UserDetailsImpl user;

        if (principal != null) {
            principalToken = (UsernamePasswordAuthenticationToken) principal;
            user = (UserDetailsImpl) principalToken.getPrincipal();
            currentUserInfo = user.getId().toString();
        } else {
            currentUserInfo = " >> currentUserInfo: Principal Null!";
        }

        System.out.println(currentUserInfo);
        return new ResponseEntity<MessageResponse>(new MessageResponse(currentUserInfo), HttpStatus.OK);
    }

    
	@PutMapping(value = "{userId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<User> update(@PathVariable("userId") Integer id, @RequestBody @Valid User user) {
		RestPreconditions.checkNotNull(userService.findUser(id), "User", "ID", id);
		return new ResponseEntity<>(this.userService.updateUser(user, id), HttpStatus.OK);
	}

	@DeleteMapping(value = "{userId}")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<MessageResponse> delete(@PathVariable("userId") int id) {
		RestPreconditions.checkNotNull(userService.findUser(id), "User", "ID", id);
		if (userService.findCurrentUser().getId() != id) {
			userService.deleteUser(id);
			return new ResponseEntity<>(new MessageResponse("User deleted!"), HttpStatus.OK);
		} else
			throw new AccessDeniedException("You can't delete yourself!");
	}
    
}
