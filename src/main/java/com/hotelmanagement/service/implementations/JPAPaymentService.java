package com.hotelmanagement.service.implementations;

import com.hotelmanagement.entity.Payment;
import com.hotelmanagement.repository.PaymentRepository;
import com.hotelmanagement.service.abstractions.PaymentService;
import org.springframework.stereotype.Service;

@Service
public class JPAPaymentService implements PaymentService {
    private PaymentRepository repo;

    public JPAPaymentService(PaymentRepository repo) {
        this.repo = repo;
    }

    @Override
    public Payment create(Payment p) {
        return repo.save(p);
    }
}
