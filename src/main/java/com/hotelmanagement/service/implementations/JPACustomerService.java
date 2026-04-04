package com.hotelmanagement.service.implementations;

import com.hotelmanagement.entity.Customer;
import com.hotelmanagement.repository.CustomerRepository;
import com.hotelmanagement.service.abstractions.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class JPACustomerService implements CustomerService {
    private CustomerRepository repo;

    public JPACustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    @Override
    public Customer create(Customer c) {

        return repo.save(c);
    }

    @Override
    public List<Customer> findAll() {
        return repo.findAll();
    }

    @Override
    public boolean deleteById(int id) {
        Optional<Customer> cs = repo.findById(id);
        if (cs.isPresent()) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public boolean update(Customer customer) {
        if (!repo.existsById(customer.getCustId())) {
            return false;
        }
        repo.save(customer);
        return true;
    }

    @Override
    public Optional<Customer> findById(int id) {
        return repo.findById(id);
    }

    @Override
    public Optional<Customer> findByEmail(String email) {
        return repo.findByEmail(email);
    }
}



