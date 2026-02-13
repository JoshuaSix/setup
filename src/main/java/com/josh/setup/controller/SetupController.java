package com.josh.setup.controller;


import java.util.List;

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
    public List<Cat> getCategories() {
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
    public Page<CatValue> getCategoryValues(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return service.getCategoryValuesPaged(id, page, size);
    }

    //  ADD VALUE (FOR YOUR REACT PAGE)
    @PostMapping("/categories/{id}/values")
    public ResponseEntity<Void> addValue(
            @PathVariable Long id,
            @RequestBody String value
    ) {
        service.addValueToCategory(id, value);
        return ResponseEntity.ok().build();
    }

    // DELETE VALUE (SOFT DELETE)
    @DeleteMapping("/categories/values/{valueId}")
    public ResponseEntity<Void> deleteValue(@PathVariable Long valueId) {
        service.disableCategoryValue(valueId);
        return ResponseEntity.noContent().build();
    }
}
