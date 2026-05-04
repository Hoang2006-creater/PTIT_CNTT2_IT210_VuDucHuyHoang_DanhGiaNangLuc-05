package com.re.danhgianangluc.repository;

import com.re.danhgianangluc.model.entity.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    Page<Vehicle> findByLicensePlateContainingIgnoreCaseOrDriverNameContainingIgnoreCase(String licensePlate, String driverName, Pageable pageable
    );
    Page<Vehicle> findByCategory_Id(Long categoryId, Pageable pageable);
    Page<Vehicle> findByCategory_IdAndLicensePlateContainingIgnoreCaseOrCategory_IdAndDriverNameContainingIgnoreCase(Long categoryId, String licensePlate, Long categoryId2, String driverName, Pageable pageable
    );
}