package com.restaurant.restaurantsystem.controller.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.restaurantsystem.Response.ApiResponse;
import com.restaurant.restaurantsystem.Response.JwtResponse;
import com.restaurant.restaurantsystem.request.CreateUserRequest;
import com.restaurant.restaurantsystem.request.LoginRequest;
import com.restaurant.restaurantsystem.service.otp.OTPInterfaceService;
import com.restaurant.restaurantsystem.service.user.IUservice;

@RestController
@RequestMapping("${api.base-path}/auth")
public class AuthController {
  @Autowired
  private IUservice userService;
  @Autowired
  private OTPInterfaceService otpService;

  @PostMapping("/signup")
  public ResponseEntity<ApiResponse> UserSignUp(@RequestBody CreateUserRequest request){
    userService.createUser(request);
    return ResponseEntity.ok(new ApiResponse(true, "200", "User created successfully, check email for OTP verification", null));
  }

  @PostMapping("/login")
  public ResponseEntity<ApiResponse> Login(@RequestBody LoginRequest request){
    JwtResponse response = userService.LoginUser(request);
    return ResponseEntity.ok(
      new ApiResponse(true, "200", "Login successful", response)
    );
  }

  @PutMapping("/verify-otp")
  public ResponseEntity<ApiResponse> verifyOtp(@RequestParam int code){
    boolean isVerified = otpService.verifyOtp(code);
    if(isVerified){
      return ResponseEntity
        .status(HttpStatus.OK)
        .body(new ApiResponse(true, "200", "Account verification successful", null));
    } else {
      return ResponseEntity
        .status(HttpStatus.EXPECTATION_FAILED)
        .body(new ApiResponse(true, "417", "Account verification failed", null));
    }
  }
}
