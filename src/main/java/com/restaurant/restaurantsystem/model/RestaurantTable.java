package com.restaurant.restaurantsystem.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper=true)
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RestaurantTable extends BaseEntity {

  private String tableName;

  @ManyToOne
  @JoinColumn(name="table_type_id")
  private TableType tableType;

  @ManyToOne
  @JoinColumn(name="restaurant_id")
  private Restaurant restaurant;

  @OneToMany(mappedBy="table")
  private List<Reservation> reservations;

  private boolean isAvailable;
  private int availableSeats;
}
