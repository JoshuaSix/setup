package com.josh.setup.controller;


import java.util.List;

import com.josh.setup.DTO.CatDTO;
import com.josh.setup.DTO.CatValuesDTO;
import com.josh.setup.model.Cat;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.josh.setup.model.CatValue;
import com.josh.setup.service.SetupService;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/setup")
@CrossOrigin(origins = "http://localhost:5173")
public class SetupController {

    private final SetupService service;

    public SetupController(SetupService service) {
        this.service = service;
    }

    //  GET ALL CATEGORIES
    @GetMapping("/categories")
    public List<CatDTO> getCategories() {
        return service.getAllCategories();
    }

    //  CREATE CATEGORY
    @PostMapping("/categories")
    public ResponseEntity<String> createCategory(@RequestBody Cat cat) {
        service.createCategory(cat);
        return ResponseEntity.ok("Category created successfully");
    }

    //  GET PAGED VALUES (FOR YOUR REACT PAGE)
    @GetMapping("/categories/{id}/values")
    public List<CatValuesDTO> getCategoryValues(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return service.getCategoryValuesPaged(id, page, size)
                .stream()
                .filter(CatValue::isActive)   // opt
                .map(value -> new CatValuesDTO(
                        value.getId(),
                        value.getValue()
                ))
                .toList();
    }

    //  ADD VALUE (FOR YOUR REACT PAGE)
    @PostMapping("/categories/{id}/values")
    public ResponseEntity<String> addValue(
            @PathVariable Long id,
            @RequestBody String value
    ) {
        service.addValueToCategory(id, value);
        return ResponseEntity.ok("Category created successfully");
    }

    // DELETE VALUE (SOFT DELETE)
    @DeleteMapping("/categories/values/{valueId}")
    public ResponseEntity<Void> deleteValue(@PathVariable Long valueId) {
        service.disableCategoryValue(valueId);
        return ResponseEntity.noContent().build();
    }

    // DELETE category (if not exists)
    @DeleteMapping("/categories/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        service.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }

    // UPDATE category (optional)
    @PutMapping("/categories/{id}")
    public ResponseEntity<String> updateCategory(@PathVariable Long id, @RequestBody Cat cat) {
        service.updateCategory(id, cat);
        return ResponseEntity.ok("Category updated successfully");
    }


}
