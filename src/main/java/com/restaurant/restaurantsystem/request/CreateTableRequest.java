package com.restaurant.restaurantsystem.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateTableRequest {
  private Long restaurantId;
  private Long tableTypeId;
  private String tableName;
}
