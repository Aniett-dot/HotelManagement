package com.hotelmanagement.service.implementations;

import com.hotelmanagement.entity.ReservationUtility;
import com.hotelmanagement.repository.ReservationUtilityRepository;
import com.hotelmanagement.service.abstractions.ReservationUtilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JPAReservationUtilityService implements ReservationUtilityService {
    private ReservationUtilityRepository repo;

    @Autowired
    public JPAReservationUtilityService(ReservationUtilityRepository repo) {
        this.repo = repo;
    }

    @Override
    public ReservationUtility create(ReservationUtility ru) {
        return repo.save(ru);
    }

    @Override
    public Optional<ReservationUtility> findById(int id) {
        return repo.findById(id);
    }

    @Override
    public List<ReservationUtility> findAll() {
        return repo.findAll();
    }

    @Override
    public boolean update(ReservationUtility ru) {
        if (!repo.existsById(ru.getResUtiId())) {
            return false;
        }
        repo.save(ru);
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
