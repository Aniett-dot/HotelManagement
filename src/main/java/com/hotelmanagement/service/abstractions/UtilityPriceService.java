package com.hotelmanagement.service.abstractions;

import com.hotelmanagement.entity.UtilityPrice;

import java.util.List;

public interface UtilityPriceService {
    List<UtilityPrice> findAll();
}
