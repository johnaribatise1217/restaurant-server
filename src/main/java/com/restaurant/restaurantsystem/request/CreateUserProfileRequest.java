package com.restaurant.restaurantsystem.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateUserProfileRequest {
  private String firstName;
  private String lastName;
  private String phoneNumber;
  private String profileImage;
}
