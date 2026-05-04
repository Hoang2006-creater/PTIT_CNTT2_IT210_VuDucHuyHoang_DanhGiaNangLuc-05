package com.re.danhgianangluc.controller;

import com.re.danhgianangluc.model.entity.Vehicle;
import com.re.danhgianangluc.service.VehicleService;
import com.re.danhgianangluc.service.ServiceCategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @Autowired
    private ServiceCategoryService categoryService;
    @GetMapping
    public String listVehicle(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long categoryId,
            Model model
    ) {

        Page<Vehicle> vehicles = vehicleService.searchAndFilter(keyword, categoryId, page);

        model.addAttribute("vehicles", vehicles);
        model.addAttribute("categories", categoryService.getAll());
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        return "vehicle-list";
    }
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        model.addAttribute("categories", categoryService.getAll());
        return "vehicle-form";
    }
    @PostMapping("/save")
    public String saveVehicle(@Valid @ModelAttribute Vehicle vehicle, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "vehicle-form";
        }
        vehicleService.save(vehicle);
        return "redirect:/vehicles";
    }
    @GetMapping("/edit/{id}")
    public String editVehicle(@PathVariable Long id, Model model) {

        Vehicle vehicle = vehicleService.findById(id);

        model.addAttribute("vehicle", vehicle);
        model.addAttribute("categories", categoryService.getAll());
        return "vehicle-edit";
    }
    @GetMapping("/delete/{id}")
    public String deleteVehicle(@PathVariable Long id) {
        vehicleService.delete(id);
        return "redirect:/vehicles";
    }
}