package com.restaurant.restaurantsystem.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VerifyOtpRequest {
  private String email;
}
