package com.re.danhgianangluc.service;

import com.re.danhgianangluc.model.entity.Vehicle;
import org.springframework.data.domain.Page;

public interface VehicleService {
    Page<Vehicle> getAll(int page);
    Page<Vehicle> searchAndFilter(String keyword, Long categoryId, int page);
    Vehicle findById(Long id);
    void save(Vehicle vehicle);
    Vehicle update(Vehicle vehicle);
    void delete(Long id);
}