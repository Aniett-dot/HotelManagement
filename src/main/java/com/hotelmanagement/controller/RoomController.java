package com.hotelmanagement.controller;

import com.hotelmanagement.dto.RoomDTO;
import com.hotelmanagement.entity.Room;
import com.hotelmanagement.service.abstractions.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("api/rooms")
public class RoomController {

    private RoomService roomService;
    @Autowired
    public RoomController(RoomService roomService){
        this.roomService = roomService;
    }

    @GetMapping
    public List<RoomDTO> findRooms(@RequestParam(required = false) LocalDate checkInDate,
                                   @RequestParam(required = false) LocalDate checkOutDate,
                                   @RequestParam(required = false) Integer capacity){
        List<Room> rooms;
        if(checkInDate != null && checkOutDate != null && capacity != null) {
            rooms = roomService.findByAvailableInDateRange(checkInDate, checkOutDate, capacity);
        } else {
            rooms = roomService.findAll();
        }
        return rooms.stream().map(RoomDTO::fromEntity).toList();
    }
}
