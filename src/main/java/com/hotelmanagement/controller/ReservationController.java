package com.hotelmanagement.controller;

import com.hotelmanagement.dto.ReservationDTO;
import com.hotelmanagement.entity.Reservation;
import com.hotelmanagement.service.abstractions.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import static com.hotelmanagement.dto.ReservationDTO.fromEntity;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private ReservationService service;

    @Autowired
    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ReservationDTO> create(@RequestBody ReservationDTO reservationDTO) {
        Reservation r = reservationDTO.toEntity();
        Reservation created = service.create(r);
        ReservationDTO dto = fromEntity(r);
        URI location = URI.create("/api/reservations/" + created.getResId());
        return ResponseEntity.created(location).body(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable int id) {
        Optional<Reservation> or = service.findById(id);
        return or.isPresent() ? ResponseEntity.ok(or.get()) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<?> findAll(@RequestParam (required = false) String email) {
        List<Reservation> all;
        if (email != null) {
            all = service.findByCustomerEmail(email);
        } else {
            all = service.findAll();
        }
        if (all.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(all.stream().map(ReservationDTO::fromEntity).toList());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody ReservationDTO reservationDTO) {
        if (id != reservationDTO.toEntity().getResId()) {
            return ResponseEntity.badRequest().body("L'id del path non coincide con l'id dell'com.hotelmanagement.entity.");
        }
        Reservation r = reservationDTO.toEntity();
        boolean update = service.update(r);
        if (!update) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(fromEntity(r));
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