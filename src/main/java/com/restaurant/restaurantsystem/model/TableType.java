package com.restaurant.restaurantsystem.model;

import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Data
@AllArgsConstructor
public class TableType {

  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  
  // @Enumerated(EnumType.STRING)
  private String type;

  private int tableCapacity;

  @ElementCollection
  @CollectionTable(
    name="time_slots",
    joinColumns=@JoinColumn(name="table_type_id")
  )
  private List<TimeSlots> timeSlots;

  @OneToMany(mappedBy="tableType")
  private List<RestaurantTable> tables;
}
