package com.restaurant.restaurantsystem.model;

import java.time.LocalTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@EqualsAndHashCode(callSuper=true)
@AllArgsConstructor
@NoArgsConstructor
public class Restaurant extends BaseEntity {

  @Column(nullable = false)
  private String name;
  @Column(nullable=false, unique=true)
  private String email;
  private String address;
  @Column(nullable=false)
  private String phoneNumber;

  private int totalTables;
  private LocalTime openingTime;
  private LocalTime closingTime;

  @OneToMany(mappedBy="restaurant")
  private List<RestaurantTable> tables;

  @OneToMany(mappedBy="restaurant")
  private List<Reservation> reservations;

  @OneToMany(mappedBy="restaurant")
  private List<User> users;
}
