package com.malak.inventory.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.malak.inventory.dtos.ApiResponse;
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
	public ResponseEntity<ApiResponse<UserDto>> getUserById(@PathVariable long userId) {
		UserDto userDto = userService.getUserById(userId);
		ApiResponse<UserDto> response = ApiResponse.success(userDto);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping
	public ResponseEntity<ApiResponse<List<UserDto>>> getUsers(){
		List<UserDto> users = userService.getUsers();
		ApiResponse<List<UserDto>> response = ApiResponse.success(users);
		return ResponseEntity.ok(response);
	}
	
	
}
