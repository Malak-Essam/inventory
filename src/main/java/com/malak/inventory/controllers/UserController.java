package com.malak.inventory.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.malak.inventory.dtos.UserDto;
import com.malak.inventory.services.UserService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;

@SecurityRequirement(name = "BearerAuth")
@RestController
@RequestMapping(path = "/api/v1/users")
@RequiredArgsConstructor
public class UserController {
	private final UserService userService;
	
	@GetMapping("/{userId}")
	public UserDto getUserById(@PathVariable long userId) {
		return userService.getUserById(userId);
	}
	
	@GetMapping
	public List<UserDto> getUsers(){
		return userService.getUsers();
	}
	
	
}
