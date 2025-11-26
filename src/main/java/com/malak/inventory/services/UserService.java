package com.malak.inventory.services;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.malak.inventory.domain.Role;
import com.malak.inventory.domain.User;
import com.malak.inventory.dtos.CreateUserDto;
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
			throw new IllegalArgumentException("there is a user with this email");
		}
		User user = new User()
				.builder()
				.name(createUserDto.getName())
				.email(createUserDto.getEmail())
				.password(passwordEncoder.encode(createUserDto.getPassword()))
				.role(role).build();
		
		return userRepository.save(user);
	}

}
