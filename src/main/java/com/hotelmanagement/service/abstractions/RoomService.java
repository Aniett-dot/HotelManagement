package com.hotelmanagement.service.abstractions;

import com.hotelmanagement.entity.Room;

import java.time.LocalDate;
import java.util.List;

public interface RoomService {
    List<Room> findAll();
    List<Room> findByAvailableInDateRange (LocalDate checkInDate, LocalDate checkOutDate, int capacity);
}
