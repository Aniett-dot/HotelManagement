package com.hotelmanagement.service.abstractions;

import com.hotelmanagement.entity.ReservationOrder;

import java.util.Optional;

public interface ReservationOrderService {
    ReservationOrder create(ReservationOrder rOrder);
    Optional<ReservationOrder> findById(int id);
    boolean update(ReservationOrder rOrder);
    boolean deleteById(int id);
}
