package com.hotelmanagement.controller;

import com.hotelmanagement.entity.UtilityPrice;
import com.hotelmanagement.service.abstractions.UtilityPriceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/utility_prices")
@CrossOrigin(origins = "http://localhost:4200")
public class UtilityPriceController {
    private UtilityPriceService service;

    @Autowired
    public UtilityPriceController(UtilityPriceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<?> findAll() {
        List<UtilityPrice> all = service.findAll();
        if (all.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(all);
    }
}
