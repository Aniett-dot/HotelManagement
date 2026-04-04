package com.hotelmanagement.service.implementations;

import com.hotelmanagement.entity.Reservation;
import com.hotelmanagement.repository.ReservationRepository;
import com.hotelmanagement.service.abstractions.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JPAReservationService implements ReservationService {
    private ReservationRepository repo;

    @Autowired
    public JPAReservationService(ReservationRepository repo) {
        this.repo = repo;
    }

    @Override
    public Reservation create(Reservation r) {
        return repo.save(r);
    }

    @Override
    public List<Reservation> findByCustomerEmail(String email) {
        return repo.findByCustomerEmail(email);
    }

    @Override
    public Optional<Reservation> findById(int id) {
        return repo.findById(id);
    }

    @Override
    public List<Reservation> findAll() {
        return repo.findAll();
    }

    @Override
    public boolean update(Reservation r) {
        if (!repo.existsById(r.getResId())) {
            return false;
        }
        repo.save(r);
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
