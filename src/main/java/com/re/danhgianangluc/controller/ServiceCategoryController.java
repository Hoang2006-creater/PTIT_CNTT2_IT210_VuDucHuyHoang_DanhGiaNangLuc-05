package com.re.danhgianangluc.controller;

import com.re.danhgianangluc.model.entity.ServiceCategory;
import com.re.danhgianangluc.service.ServiceCategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class ServiceCategoryController {

    @Autowired
    private ServiceCategoryService categoryService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("categories", categoryService.getAll());
        return "category-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("category", new ServiceCategory());
        return "category-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute ServiceCategory category, BindingResult result) {
        if (result.hasErrors()) {
            return "category-form";
        }
        categoryService.save(category);
        return "redirect:/categories";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        ServiceCategory category = categoryService.findById(id);
        model.addAttribute("category", category);
        return "category-edit";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        categoryService.delete(id);
        return "redirect:/categories";
    }
}