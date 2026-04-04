package com.hotelmanagement.repository;

import com.hotelmanagement.entity.ReservationUtility;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationUtilityRepository extends JpaRepository<ReservationUtility, Integer> {
}
