package com.re.danhgianangluc.service;

import com.re.danhgianangluc.model.entity.ServiceCategory;
import com.re.danhgianangluc.model.entity.Vehicle;
import com.re.danhgianangluc.repository.ServiceCategoryRepository;
import com.re.danhgianangluc.repository.VehicleRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceCategoryServiceImpl implements ServiceCategoryService {

    @Autowired
    private ServiceCategoryRepository categoryRepo;

    @Autowired
    private VehicleRepository vehicleRepo;

    @Override
    public List<ServiceCategory> getAll() {
        return categoryRepo.findAll();
    }

    @Override
    public ServiceCategory findById(Long id) {
        return categoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy category"));
    }

    @Override
    public ServiceCategory save(ServiceCategory category) {
        return categoryRepo.save(category);
    }

    @Override
    public ServiceCategory update(ServiceCategory category) {
        return categoryRepo.save(category);
    }

    @Override
    @Transactional
    public void delete(Long id) {

        ServiceCategory category = categoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy category"));
        List<Vehicle> vehicles = category.getVehicles();
        for (Vehicle v : vehicles) {
            v.setCategory(null);
        }
        vehicleRepo.saveAll(vehicles);
        categoryRepo.delete(category);
    }
}