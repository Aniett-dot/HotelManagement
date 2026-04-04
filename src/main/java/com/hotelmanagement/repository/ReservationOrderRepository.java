package com.hotelmanagement.repository;

import com.hotelmanagement.entity.Customer;
import com.hotelmanagement.entity.ReservationOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReservationOrderRepository extends JpaRepository<ReservationOrder, Integer> {
    Optional<ReservationOrder> findByCustomer(Customer c);
}
