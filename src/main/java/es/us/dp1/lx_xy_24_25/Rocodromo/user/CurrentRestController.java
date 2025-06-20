package es.us.dp1.lx_xy_24_25.Rocodromo.user;

import java.security.Principal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.lx_xy_24_25.Rocodromo.auth.payload.response.MessageResponse;
import es.us.dp1.lx_xy_24_25.Rocodromo.configuration.services.UserDetailsImpl;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/v1/currentuser")
public class CurrentRestController {

    @GetMapping
    public ResponseEntity<MessageResponse> getCurrentUser(Principal principal){
        String currentUserInfo = "-------";
        UsernamePasswordAuthenticationToken principalToken;

        UserDetailsImpl user;


        if(principal !=null){
            principalToken =(UsernamePasswordAuthenticationToken) principal;
            user = (UserDetailsImpl) principalToken.getPrincipal();
            currentUserInfo = ">> currentUserInfo Id: "  +user.getId() 
                      + "- Username: " + user.getUsername()
                      + "- Password:" + user.getPassword();
        }
        else{
            currentUserInfo = ">> currentUserInfo: Principal Null ";
        }
        System.out.println(currentUserInfo);
        return new ResponseEntity<MessageResponse>(new MessageResponse(currentUserInfo), HttpStatus.OK);

    }

    @GetMapping("path")
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    
}
