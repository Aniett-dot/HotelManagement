package com.hotelmanagement.repository;

import com.hotelmanagement.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Integer> {

    @Query("""
            
            SELECT r 
            FROM Room r
            WHERE NOT EXISTS (
                SELECT 1 
                FROM Reservation res
                WHERE res.checkInDate < :checkOutDate 
                AND res.checkOutDate > :checkInDate AND res.room.roomNumber = r.roomNumber                
            ) AND r.capacity >= :capacity
            
            """)
    List<Room> findByAvailableInDateRange (@Param("checkInDate")LocalDate checkInDate,
                                           @Param("checkOutDate") LocalDate checkOutDate,
                                           @Param("capacity") int capacity);

}
