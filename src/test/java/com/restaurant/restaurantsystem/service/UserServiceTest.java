package com.restaurant.restaurantsystem.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.argThat;

import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.restaurant.restaurantsystem.Exception.AlreadyExistsException;
import com.restaurant.restaurantsystem.model.User;
import com.restaurant.restaurantsystem.model.UserRole;
import com.restaurant.restaurantsystem.repository.UserRepository;
import com.restaurant.restaurantsystem.request.CreateUserRequest;
import com.restaurant.restaurantsystem.service.otp.OTPInterfaceService;
import com.restaurant.restaurantsystem.service.user.UserServiceImplementation;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
  @Mock
  private UserRepository userRepository;
  @Mock
  private PasswordEncoder passwordEncoder;
  @Mock
  private OTPInterfaceService otpService;
  @InjectMocks
  private UserServiceImplementation userService;
  private CreateUserRequest request;
  
  @BeforeEach
  void setup(){
    request = new CreateUserRequest();
    request.setEmail("test@example.com");
    request.setPassword("password123");
    request.setRole(UserRole.ADMIN);
  }

  @Test
  void shouldCreateUserSuccessfully(){
    when(userRepository.existsByEmail(request.getEmail())).thenReturn(false);
    when(passwordEncoder.encode(request.getPassword())).thenReturn("encodedPassword");

    User savedUser = new User();
    savedUser.setId(1L);
    savedUser.setEmail(request.getEmail());
    savedUser.setRole(UserRole.ADMIN);
    savedUser.setVerified(false);

    when(userRepository.save(any(User.class))).thenReturn(savedUser);

    // Very important: stub the OTP call so it doesn't fail
    doNothing().when(otpService).saveOtpCodeForUser(anyString());
    userService.createUser(request);

    verify(userRepository, times(1)).existsByEmail(request.getEmail());
    verify(passwordEncoder, times(1)).encode(request.getPassword());
    verify(userRepository).save(argThat(u ->
      u.getEmail().equals("test@example.com") &&
      u.isVerified() == false &&
      "encodedPassword".equals(u.getPassword())
    ));
    verify(otpService).saveOtpCodeForUser("test@example.com");
  }

  @Test
  void shouldThrowExceptionWhenUserAlreadyExists(){
    when(userRepository.existsByEmail(request.getEmail())).thenReturn(true);
    AlreadyExistsException exception = assertThrows(
      AlreadyExistsException.class,
      () -> userService.createUser(request)
    );

    assertEquals(
      "User with email test@example.com already exists", 
      exception.getMessage()
    );
    verify(userRepository).existsByEmail(request.getEmail());
    verify(userRepository, never()).save(any(User.class));
  }
}
