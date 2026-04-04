package com.hotelmanagement.controller;

import com.hotelmanagement.dto.ReservationOrderDTO;
import com.hotelmanagement.entity.ReservationOrder;
import com.hotelmanagement.service.abstractions.ReservationOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

import static com.hotelmanagement.dto.ReservationOrderDTO.fromEntity;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/reservation_orders")
public class ReservationOrderController {
    private ReservationOrderService service;

    @Autowired
    public ReservationOrderController(ReservationOrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ReservationOrderDTO> create(@RequestBody ReservationOrderDTO reservationOrderDTO) {
        ReservationOrder ro = reservationOrderDTO.toEntity();
        ReservationOrder created = service.create(ro);
        ReservationOrderDTO dto = fromEntity(ro);
        URI location = URI.create("/api/reservation_order/" + created.getResOrderId());
        return ResponseEntity.created(location).body(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable int id) {
        Optional<ReservationOrder> oro = service.findById(id);
        return oro.isPresent() ? ResponseEntity.ok(oro.get()) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody ReservationOrderDTO reservationOrderDTO) {
        if (id != reservationOrderDTO.toEntity().getResOrderId()) {
            return ResponseEntity.badRequest().body("L'id del path non coincide con l'id dell'com.hotelmanagement.entity.");
        }
        ReservationOrder ro = reservationOrderDTO.toEntity();
        boolean update = service.update(ro);
        if (!update) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(fromEntity(ro));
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
