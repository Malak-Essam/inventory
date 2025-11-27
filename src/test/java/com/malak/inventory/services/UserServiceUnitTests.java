package com.malak.inventory.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.malak.inventory.domain.Role;
import com.malak.inventory.domain.User;
import com.malak.inventory.dtos.CreateUserDto;
import com.malak.inventory.dtos.UserDto;
import com.malak.inventory.exception.ResourceNotFoundException;
import com.malak.inventory.repositories.UserRepository;

@ExtendWith(MockitoExtension.class)
public class UserServiceUnitTests {

	//what we gonna test is we going to test each method, 
	//test it correct and wrong cases.
	
	//lets focus on the first get user by id and return list of usersDto
	//this method depends on userRepository to return a user when id is specified 
	
	@Mock
	private UserRepository userRepository;
	
	@Mock
	private PasswordEncoder passwordEncoder;
	
	@InjectMocks
	private UserService userService;
	
	@Test
	public void getUserById_shouldReturnUserDto() {
		//given
		long userId = 1;
		User user = User
				.builder()
				.id(userId)
				.name("test")
				.email("test@test.com")
				.role(Role.USER)
				.build();
				
		//when
		when(userRepository.findById(userId)).thenReturn(Optional.of(user));
		UserDto userDto = userService.getUserById(userId);
		//then
		assertThat(userDto.getId()).isEqualTo(userId);
		assertThat(userDto.getName()).isEqualTo(user.getName());
		assertThat(userDto.getEmail()).isEqualTo(user.getEmail());
		assertThat(userDto.getRole()).isEqualTo(user.getRole());
		
		verify(userRepository).findById(userId);
	}
	
	@Test
	public void getUserById_shouldThrowResourcesNotFoundException() {
		//given
		long unkownId = 1;
		//when
		when(userRepository.findById(unkownId)).thenReturn(Optional.empty());
		
		//then
		assertThatThrownBy(() -> userService.getUserById(unkownId))
		.isInstanceOf(ResourceNotFoundException.class);
		
	}
	
	@Test
	public void createUser_shouldReturnUser() {
		//given
		Role role = Role.USER;
		CreateUserDto userDto = CreateUserDto
				.builder()
				.name("test")
				.email("test@test.com")
				.password("test")
				.build();
		String encodedPassword = "encodedPassword123";
		
		User savedUser = User
				.builder()
				.id(1L)
				.name("test")
				.email("test@test.com")
				.password(encodedPassword)
				.role(role)
				.build();
		//when
		when(userRepository.findByEmail("test@test.com")).thenReturn(Optional.empty());
		when(passwordEncoder.encode("test")).thenReturn(encodedPassword);
		when(userRepository.save(any(User.class))).thenReturn(savedUser);
		
		User created = userService.createUser(userDto, role);
		
		//then
		verify(userRepository).findByEmail("test@test.com");
		verify(passwordEncoder).encode("test");
		verify(userRepository).save(any(User.class));
		
		assertThat(created.getId()).isEqualTo(1L);
		assertThat(created.getName()).isEqualTo(userDto.getName());
		assertThat(created.getEmail()).isEqualTo(userDto.getEmail());
		assertThat(created.getPassword()).isEqualTo(encodedPassword);
	    assertThat(created.getRole()).isEqualTo(role);
	}
	
}
