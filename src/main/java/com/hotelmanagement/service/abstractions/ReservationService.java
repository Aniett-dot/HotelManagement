package com.hotelmanagement.service.abstractions;

import com.hotelmanagement.entity.Reservation;

import java.util.List;
import java.util.Optional;

public interface ReservationService {
    Reservation create(Reservation r);
    List<Reservation> findByCustomerEmail(String email);
    Optional<Reservation> findById(int id);
    List<Reservation> findAll();
    boolean update(Reservation r);
    boolean deleteById(int id);
}
