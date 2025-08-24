package com.microservice.auth_api.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.auth_api.Entities.User;
import com.microservice.auth_api.dtos.LoginUserDto;
import com.microservice.auth_api.dtos.RegisterUserDto;
import com.microservice.auth_api.responses.LoginResponse;
import com.microservice.auth_api.services.AuthenticationService;
import com.microservice.auth_api.services.JwtServices;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

	@Autowired
	private final JwtServices jwtService;
    
	@Autowired
    private final AuthenticationService authenticationService;

    public AuthenticationController(JwtServices jwtService, AuthenticationService authenticationService) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/signup")
    public ResponseEntity<User> register(@RequestBody RegisterUserDto registerUserDto) {
        User registeredUser = authenticationService.signup(registerUserDto);

        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authenticate(@RequestBody LoginUserDto loginUserDto) {
        User authenticatedUser = authenticationService.authenticate(loginUserDto);

        String jwtToken = jwtService.generateToken(authenticatedUser);

        LoginResponse loginResponse = new LoginResponse();
        
        loginResponse.setToken(jwtToken);
        loginResponse.setExpiresIn(jwtService.getExpirationTime());
        		

        return ResponseEntity.ok(loginResponse);
    }
}
