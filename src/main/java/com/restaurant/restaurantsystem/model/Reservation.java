package com.restaurant.restaurantsystem.model;

import java.time.LocalDate;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@EqualsAndHashCode(callSuper=true)
@AllArgsConstructor
@NoArgsConstructor
public class Reservation extends BaseEntity{

  private String fullName;
  private String email;
  private String phoneNumber;
  private int numOfSeats;

  @ManyToOne
  @JoinColumn(name="restaurant_id")
  private Restaurant restaurant;

  @ManyToOne
  @JoinColumn(name="table_id")
  private RestaurantTable table;

  private LocalDate reservationDate;
  
  @Embedded
  private ReservationTime reservationTime;
}
