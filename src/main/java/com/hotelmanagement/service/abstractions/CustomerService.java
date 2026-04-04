package com.hotelmanagement.service.abstractions;

import com.hotelmanagement.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerService {
    Customer create (Customer c);
    List<Customer> findAll();
    boolean deleteById(int id);
    boolean update (Customer customer);
    Optional<Customer> findById(int id);
    Optional<Customer> findByEmail(String email);
}
