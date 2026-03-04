package com.restaurant.restaurantsystem.request;

import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateRestaurantRequest {
  private String name;
  private String address;
  private String phoneNumber;
  private String email;

  private LocalTime openingTime;
  private LocalTime closingTime;
}
