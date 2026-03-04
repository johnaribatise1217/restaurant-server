package com.restaurant.restaurantsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.restaurant.restaurantsystem.model.OTP;

@Repository
public interface OTPRepository extends JpaRepository<OTP, Long>{
  boolean existsByCode(int code);

  OTP findByCode(int code);

  OTP findByUserId(Long id);
}
