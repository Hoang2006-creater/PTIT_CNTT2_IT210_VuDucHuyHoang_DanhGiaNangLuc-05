package com.re.danhgianangluc.service;

import com.re.danhgianangluc.model.entity.Vehicle;
import com.re.danhgianangluc.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Override
    public Page<Vehicle> getAll(int page) {
        Pageable pageable = PageRequest.of(page, 5);
        return vehicleRepository.findAll(pageable);
    }

    @Override
    public Page<Vehicle> searchAndFilter(String keyword, Long categoryId, int page) {
        Pageable pageable = PageRequest.of(page, 5);
        if ((keyword == null || keyword.isEmpty()) && categoryId == null) {
            return vehicleRepository.findAll(pageable);
        }
        if (categoryId == null) {
            return vehicleRepository
                    .findByLicensePlateContainingIgnoreCaseOrDriverNameContainingIgnoreCase(
                            keyword, keyword, pageable);
        }
        if (keyword == null || keyword.isEmpty()) {
            return vehicleRepository.findByCategory_Id(categoryId, pageable);
        }
        return vehicleRepository
                .findByCategory_IdAndLicensePlateContainingIgnoreCaseOrCategory_IdAndDriverNameContainingIgnoreCase(
                        categoryId, keyword,
                        categoryId, keyword,
                        pageable);
    }
    @Override
    public Vehicle findById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy xe"));
    }
    @Override
    public void save(Vehicle vehicle) {
        validate(vehicle);
        vehicleRepository.save(vehicle);
    }
    @Override
    public Vehicle update(Vehicle vehicle) {
        validate(vehicle);
        return vehicleRepository.save(vehicle);
    }
    @Override
    public void delete(Long id) {
        vehicleRepository.deleteById(id);
    }
    private void validate(Vehicle v) {
        if (v.getJoinDate() != null && v.getJoinDate().isAfter(java.time.LocalDate.now())) {
            throw new IllegalArgumentException("date không được là tương lai");
        }
    }
}