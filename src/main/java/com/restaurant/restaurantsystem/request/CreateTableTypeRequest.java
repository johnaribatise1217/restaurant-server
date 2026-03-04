package com.restaurant.restaurantsystem.request;

import java.util.List;

import com.restaurant.restaurantsystem.model.TimeSlots;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateTableTypeRequest {
  private String type;
  private int tableCapacity;
  private List<TimeSlots> timeSlots;
}
