package com.hotelmanagement.service.implementations;

import com.hotelmanagement.entity.UtilityPrice;
import com.hotelmanagement.repository.UtilityPriceRepository;
import com.hotelmanagement.service.abstractions.UtilityPriceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JPAUtilityPriceService implements UtilityPriceService {
    private UtilityPriceRepository repo;

    @Autowired
    public JPAUtilityPriceService(UtilityPriceRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<UtilityPrice> findAll() {
        return repo.findAll();
    }
}
