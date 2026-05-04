package com.re.danhgianangluc.service;

import com.re.danhgianangluc.model.entity.ServiceCategory;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ServiceCategoryService {
    List<ServiceCategory> getAll();
    ServiceCategory findById(Long id);
    ServiceCategory save(ServiceCategory category);
    ServiceCategory update(ServiceCategory category);
    void delete(Long id);
}
