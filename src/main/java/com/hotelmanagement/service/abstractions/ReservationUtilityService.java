package com.hotelmanagement.service.abstractions;

import com.hotelmanagement.entity.ReservationUtility;

import java.util.List;
import java.util.Optional;

public interface ReservationUtilityService {
    ReservationUtility create(ReservationUtility ru);
    Optional<ReservationUtility> findById(int id);
    List<ReservationUtility> findAll();
    boolean update(ReservationUtility ru);
    boolean deleteById(int id);
}
