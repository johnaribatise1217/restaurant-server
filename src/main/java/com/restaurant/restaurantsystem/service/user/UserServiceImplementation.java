package com.restaurant.restaurantsystem.service.user;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.restaurant.restaurantsystem.Exception.AccountNotVerifiedException;
import com.restaurant.restaurantsystem.Exception.AlreadyExistsException;
import com.restaurant.restaurantsystem.Response.JwtResponse;
import com.restaurant.restaurantsystem.model.User;
import com.restaurant.restaurantsystem.repository.UserRepository;
import com.restaurant.restaurantsystem.request.CreateUserProfileRequest;
import com.restaurant.restaurantsystem.request.CreateUserRequest;
import com.restaurant.restaurantsystem.request.LoginRequest;
import com.restaurant.restaurantsystem.security.jwt.JwtService;
import com.restaurant.restaurantsystem.security.user.AdminUserDetails;
import com.restaurant.restaurantsystem.service.otp.OTPInterfaceService;
import com.restaurant.restaurantsystem.service.otp.OtpServiceImplementation;

@Service
public class UserServiceImplementation implements IUservice{
  @Autowired
  private UserRepository userRepository;
  @Autowired
  private PasswordEncoder passwordEncoder;
  @Autowired
  private AuthenticationManager authenticationManager;
  @Autowired
  private JwtService jwtService;
  @Autowired
  private OTPInterfaceService otpService;

  @Override
  public User getUserByEmail(String email){
    return Optional.ofNullable(
      userRepository.findByEmail(email)
    ).orElseThrow(
      () -> new UsernameNotFoundException("user does not exist")
    );
  }

  @Override
  public void createUser(CreateUserRequest request) {
    if(!request.getRole().name().equals("ADMIN")){
      throw new IllegalArgumentException("illegal role inputed");
    }
    Optional.of(request)
      .filter(user -> !userRepository.existsByEmail(request.getEmail()))
      .map((CreateUserRequest req) -> {
        User user = new User();
        user.setEmail(req.getEmail());
        user.setVerified(false);
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(req.getRole());
        user.setCreatedBy(req.getEmail());

        return userRepository.save(user);
      }).orElseThrow(() -> new AlreadyExistsException("User with email "+ request.getEmail() + " already exists"));

    otpService.saveOtpCodeForUser(request.getEmail());
  }

  @Override
  public JwtResponse LoginUser(LoginRequest request) {
    Authentication authentication = authenticationManager.authenticate(
      new UsernamePasswordAuthenticationToken(
        request.getEmail(), 
        request.getPassword()
      )
    );

    var user = this.getUserByEmail(request.getEmail());
    if(!user.isVerified()){
      throw new AccountNotVerifiedException("Account not verified, check mail for verification link");
    }

    return generateLoginToken(authentication);
  }

  private JwtResponse generateLoginToken(Authentication authentication){
    SecurityContextHolder.getContext().setAuthentication(authentication);
    String jwt = jwtService.generateTokenForUser(authentication);
    AdminUserDetails userDetails = (AdminUserDetails) authentication.getPrincipal();
    return new JwtResponse(userDetails.getId(), jwt);
  }

  @Override
  public void createSubAdminUser(CreateUserRequest request) {
    
  }

  @Override
  public void createUserProfile(CreateUserProfileRequest request) {
    
  }
}
