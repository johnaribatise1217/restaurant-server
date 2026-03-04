package com.restaurant.restaurantsystem.Response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtResponse {
  private Long userId;
  private String token;
}
