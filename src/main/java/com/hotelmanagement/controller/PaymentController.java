package com.hotelmanagement.controller;

import com.hotelmanagement.dto.PaymentDTO;
import com.hotelmanagement.entity.Payment;
import com.hotelmanagement.service.abstractions.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

import static com.hotelmanagement.dto.PaymentDTO.*;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("api/payments")
public class PaymentController {
    private PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PaymentDTO> create(@RequestBody PaymentDTO paymentDTO) {
        Payment p = paymentDTO.toEntity();
        Payment created = service.create(p);
        PaymentDTO dto = fromPayment(created);
        URI location = URI.create("/api/payments" + created.getPaymentId());
        return ResponseEntity.created(location).body(dto);
    }
}
