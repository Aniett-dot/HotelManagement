package com.hotelmanagement.service.implementations;

import com.hotelmanagement.entity.Room;
import com.hotelmanagement.repository.RoomRepository;
import com.hotelmanagement.service.abstractions.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class JPARoomService implements RoomService {

    private RoomRepository repo;

    @Autowired
    public JPARoomService(RoomRepository repo){
        this.repo = repo;
    }

    @Override
    public List<Room> findAll(){return repo.findAll();}

    @Override
    public List<Room> findByAvailableInDateRange(LocalDate checkInDate, LocalDate checkOutDate, int capacity) {
        return repo.findByAvailableInDateRange(checkInDate,checkOutDate, capacity);
    }
}
