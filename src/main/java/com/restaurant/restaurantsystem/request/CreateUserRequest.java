package com.restaurant.restaurantsystem.request;

import com.restaurant.restaurantsystem.model.UserRole;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserRequest {
  private String email;
  private String password;
  private UserRole role;
}
