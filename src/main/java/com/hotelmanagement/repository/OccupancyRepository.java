package com.hotelmanagement.repository;

import com.hotelmanagement.entity.Occupancy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OccupancyRepository extends JpaRepository<Occupancy, Integer> {
}
