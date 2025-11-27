package com.malak.inventory.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.malak.inventory.domain.Role;
import com.malak.inventory.domain.User;
import com.malak.inventory.dtos.CreateUserDto;
import com.malak.inventory.dtos.LoginRequest;
import com.malak.inventory.security.CustomUserDetails;
import com.malak.inventory.security.JwtService;
import com.malak.inventory.services.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;


    @PostMapping("/register")
    public String register( @RequestBody CreateUserDto createUserDto) {
	    User createdUser = userService.createUser(createUserDto, Role.USER);
	    
	    // Generate JWT for the new user
	    String token = jwtService.generateToken(createdUser.getEmail(), createdUser.getRole());
	
	   
	    return token;
}

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) throws Exception{
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

            String jwtToken = jwtService.generateToken(authentication.getName(), userDetails.getUser().getRole());

            return ResponseEntity.ok(jwtToken);
        } catch (AuthenticationException e) {
            log.error("Authentication failed for {}: {}", request.getEmail(), e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("invalid credentials");
        } catch (Exception e) {
        	log.error("Unexpected error during login for {}: {}", request.getEmail(), e.getMessage(), e);
        	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("internal error");
        }
        
    }

}
