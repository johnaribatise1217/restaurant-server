package com.restaurant.restaurantsystem.service.user;

import com.restaurant.restaurantsystem.Response.JwtResponse;
import com.restaurant.restaurantsystem.model.User;
import com.restaurant.restaurantsystem.request.CreateUserProfileRequest;
import com.restaurant.restaurantsystem.request.CreateUserRequest;
import com.restaurant.restaurantsystem.request.LoginRequest;

public interface IUservice {
  void createUser(CreateUserRequest request);
  User getUserByEmail(String email);
  JwtResponse LoginUser(LoginRequest request);
  void createUserProfile(CreateUserProfileRequest request);
  void createSubAdminUser(CreateUserRequest request);
}