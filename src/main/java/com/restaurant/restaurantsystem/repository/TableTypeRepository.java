package com.restaurant.restaurantsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.restaurant.restaurantsystem.model.TableType;

@Repository
public interface TableTypeRepository extends JpaRepository<TableType, Long> {

}
