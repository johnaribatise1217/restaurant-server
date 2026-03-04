package com.restaurant.restaurantsystem.service.restaurant;

import com.restaurant.restaurantsystem.request.CreateRestaurantRequest;
import com.restaurant.restaurantsystem.request.CreateTableRequest;
import com.restaurant.restaurantsystem.request.CreateTableTypeRequest;

public interface IRestaurantService {
  void createRestaurant(CreateRestaurantRequest request, Long userId);
  void updateRestaurant();
  void deleteRestaurant();

  void createTable(CreateTableRequest request, Long userId);
  void createTableType(CreateTableTypeRequest request, Long userId);
}
