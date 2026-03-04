package com.restaurant.restaurantsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurant.restaurantsystem.model.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long>{

}
