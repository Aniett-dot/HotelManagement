package com.hotelmanagement.service.implementations;

import com.hotelmanagement.entity.ReservationOrder;
import com.hotelmanagement.repository.ReservationOrderRepository;
import com.hotelmanagement.service.abstractions.ReservationOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class JPAReservationOrderService implements ReservationOrderService {
    private ReservationOrderRepository repo;

    @Autowired
    public JPAReservationOrderService(ReservationOrderRepository repo) {
        this.repo = repo;
    }

    @Override
    public ReservationOrder create(ReservationOrder rOrder) {
        return repo.save(rOrder);
    }

    @Override
    public Optional<ReservationOrder> findById(int id) {
        return repo.findById(id);
    }

    @Override
    public boolean update(ReservationOrder rOrder) {
        if (!repo.existsById(rOrder.getResOrderId())) {
            return false;
        }
        repo.save(rOrder);
        return true;
    }

    @Override
    public boolean deleteById(int id) {
        if (!repo.existsById(id)) {
            return false;
        }
        repo.deleteById(id);
        return true;
    }
}
