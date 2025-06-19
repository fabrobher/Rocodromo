package es.us.dp1.lx_xy_24_25.Rocodromo.user;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.lx_xy_24_25.Rocodromo.auth.payload.response.MessageResponse;

@RestController
@RequestMapping("/api/v1/currentuser")
public class CurrentRestController {

    @GetMapping
    public ResponseEntity<MessageResponse> getCurrentUser(){
        String currentUserInfo = "-------";
        return new ResponseEntity<MessageResponse>(new MessageResponse(currentUserInfo), HttpStatus.OK);

    }
}
