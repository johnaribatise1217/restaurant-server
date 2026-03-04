package com.restaurant.restaurantsystem.model;

import java.time.LocalDateTime;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class TimeSlots {
  private LocalDateTime availableFrom;
  private LocalDateTime availableTo;
}
