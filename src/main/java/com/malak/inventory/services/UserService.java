package com.malak.inventory.services;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.malak.inventory.domain.Role;
import com.malak.inventory.domain.User;
import com.malak.inventory.dtos.CreateUserDto;
import com.malak.inventory.dtos.UserDto;
import com.malak.inventory.exception.ResourceAlreadyExistsException;
import com.malak.inventory.exception.ResourceNotFoundException;
import com.malak.inventory.repositories.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public User createUser(CreateUserDto createUserDto, Role role) {
		Optional<User> optionalUser =  userRepository.findByEmail(createUserDto.getEmail());
		if(optionalUser.isPresent()) {
			throw new ResourceAlreadyExistsException("Email is Already taken");
		}
		
		User user = User
				.builder()
				.name(createUserDto.getName())
				.email(createUserDto.getEmail())
				.password(passwordEncoder.encode(createUserDto.getPassword()))
				.role(role).build();
		
		return userRepository.save(user);
	}

	public UserDto getUserById(long userId) {
		User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("no user with this id"));
		return UserDto
				.builder()
				.id(user.getId())
				.name(user.getName())
				.email(user.getEmail())
				.role(user.getRole())
				.build();
	}

	public List<UserDto> getUsers() {
		List<User> users = userRepository.findAll();
		List<UserDto> usersDto = users.stream().map(user -> 
			UserDto
			.builder()
			.id(user.getId())
			.name(user.getName())
			.email(user.getEmail())
			.role(user.getRole())
			.build()).toList();
		return usersDto;
	}

}
