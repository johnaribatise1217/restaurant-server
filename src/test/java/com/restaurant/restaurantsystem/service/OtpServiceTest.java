package com.restaurant.restaurantsystem.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.restaurant.restaurantsystem.model.OTP;
import com.restaurant.restaurantsystem.model.User;
import com.restaurant.restaurantsystem.model.UserRole;
import com.restaurant.restaurantsystem.repository.OTPRepository;
import com.restaurant.restaurantsystem.service.otp.OtpServiceImplementation;
import com.restaurant.restaurantsystem.service.user.IUservice;

@ExtendWith(MockitoExtension.class)
public class OtpServiceTest {
  @Mock
  private OTPRepository otpRepository;
  @Mock
  private IUservice userService;
  @InjectMocks
  private OtpServiceImplementation otpService;

  private User testUser;
  private OTP testOtp;
  
  @BeforeEach
  void setUp(){
    testUser = new User();
    testUser.setId(1L);
    testUser.setEmail("test@example.com");
    testUser.setPassword("password123");
    testUser.setRole(UserRole.ADMIN);
    testUser.setVerified(false);

    testOtp = new OTP();
    testOtp.setUser(testUser);
    testOtp.setId(1L);
    testOtp.setCode(1234);
    testOtp.setCreatedAt(LocalDateTime.now());
    testOtp.setExpiryTime(15);
  }

  @Test
  void shouldSaveOtpCodeForUser(){
    String email = "test@example.com";
    when(userService.getUserByEmail(email)).thenReturn(testUser);
    when(otpRepository.existsByCode(anyInt())).thenReturn(false);

    ArgumentCaptor<OTP> otpCaptor = ArgumentCaptor.forClass(OTP.class);
    when(otpRepository.save(otpCaptor.capture())).thenAnswer(inv -> otpCaptor.getValue());
    otpService.saveOtpCodeForUser(email);

    verify(userService, times(1)).getUserByEmail(email);

    OTP savedOtp = otpCaptor.getValue();
    assertNotNull(savedOtp);
    assertEquals(testUser, savedOtp.getUser());
    assertTrue(savedOtp.getCode() >= 1000 && savedOtp.getCode() <= 9999);

    verify(otpRepository, times(1)).save(any(OTP.class));
  }
}
