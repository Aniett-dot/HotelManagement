package com.hotelmanagement.controller;

import com.hotelmanagement.dto.CustomerDTO;
import com.hotelmanagement.entity.Customer;
import com.hotelmanagement.service.abstractions.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

import static com.hotelmanagement.dto.CustomerDTO.*;

@RestController
@RequestMapping("api/customers")
@CrossOrigin(origins = "http://localhost:4200")
public class CustomerController {
    private CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<?> findCustomer(@RequestParam(required = false) String email) {
        if (email != null) {
            Optional<Customer> oc = service.findByEmail(email);
            if (oc.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            Customer found = oc.get();
            return ResponseEntity.ok().body(fromEntity(found));
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<CustomerDTO> create(@RequestBody CustomerDTO customerDTO) {
        Customer customer = customerDTO.toEntity();
        Customer created = service.create(customer);
        CustomerDTO dto = CustomerDTO.fromEntity(created);
        URI location = URI.create("/api/customer/" + created.getCustId());
        return ResponseEntity.created(location).body(dto);
    }
}
