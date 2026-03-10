package com.odegaa.oauth2.users;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping("/user")
    public ResponseEntity<UserDTO> getUser(Principal principal) {
        if (principal instanceof AbstractAuthenticationToken) {
            return ResponseEntity.ok(service.getUserFromAuthentication((AbstractAuthenticationToken) principal));
        } else {
            throw new IllegalArgumentException("Principal type not supported");
        }
    }

    @GetMapping("/get")
    public Principal hello(Principal principal) {
        return principal;
    }

}
