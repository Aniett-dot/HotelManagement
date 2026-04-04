package com.hotelmanagement.controller;

import com.hotelmanagement.dto.ReservationUtilityDTO;
import com.hotelmanagement.entity.ReservationUtility;
import com.hotelmanagement.service.abstractions.ReservationUtilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import static com.hotelmanagement.dto.ReservationUtilityDTO.fromEntity;

@RestController
@RequestMapping("/api/reservation_utilities")
@CrossOrigin(origins = "http://localhost:4200")
public class ReservationUtilityController {
    private ReservationUtilityService service;

    @Autowired
    public ReservationUtilityController(ReservationUtilityService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ReservationUtilityDTO> create(@RequestBody ReservationUtilityDTO reservationUtilityDTO) {
        ReservationUtility ru = reservationUtilityDTO.toReservationUtility();
        ReservationUtility created = service.create(ru);
        ReservationUtilityDTO dto = fromEntity(ru);
        URI location = URI.create("/api/reservation_utilities/" + created.getResUtiId());
        return ResponseEntity.created(location).body(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable int id) {
        Optional<ReservationUtility> oru = service.findById(id);
        return oru.isPresent() ? ResponseEntity.ok(oru.get()) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<?> findAll() {
        List<ReservationUtility> all = service.findAll();
        if (all.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(all);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody ReservationUtilityDTO reservationUtilityDTO) {
        if (id != reservationUtilityDTO.toReservationUtility().getResUtiId()) {
            return ResponseEntity.badRequest().body("L'id del path non coincide con l'id dell'com.hotelmanagement.entity.");
        }
        ReservationUtility ru = reservationUtilityDTO.toReservationUtility();
        boolean update = service.update(ru);
        if (!update) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(fromEntity(ru));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        boolean deleted = service.deleteById(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
