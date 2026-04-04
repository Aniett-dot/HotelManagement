package com.hotelmanagement.repository;

import com.hotelmanagement.entity.Reservation;
import com.hotelmanagement.entity.ReservationOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
    @Query("""
            SELECT r 
            FROM Reservation r
            WHERE r.reservationOrder.customer.email = :email
            """)
    List<Reservation> findByCustomerEmail(@Param("email") String email);

    Optional<Reservation> findByRoomRoomNumber(int roomNumber);

    @Query("""
            SELECT r 
            FROM Reservation r 
            WHERE r.checkInDate < :checkOutDate
            AND r.checkOutDate > :checkInDate
            """)

    List<Reservation> findByOccupationPeriod(@Param("checkOutDate") LocalDate checkOutDate,
                                             @Param("checkInDate")  LocalDate checkInDate);

    Optional<Reservation> findByReservationOrder(ReservationOrder rOrder);
}
