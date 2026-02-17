package com.josh.setup.service;

import com.josh.setup.DTO.CatDTO;
import com.josh.setup.DTO.CatValuesDTO;
import com.josh.setup.model.Cat;
import com.josh.setup.model.CatValue;
import com.josh.setup.repository.CategoryRepository;
import com.josh.setup.repository.CategoryValueRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SetupService {

    private final CategoryRepository categoryRepo;
    private final CategoryValueRepository valueRepo;

    public SetupService(CategoryRepository categoryRepo,
                        CategoryValueRepository valueRepo) {
        this.categoryRepo = categoryRepo;
        this.valueRepo = valueRepo;
    }

    //  GET ALL CATEGORIES
public List<CatDTO> getAllCategories() {

    return categoryRepo.findAll()
            .stream()
            .filter(Cat::isActive)
            .map(cat -> new CatDTO(
                    cat.getId(),
                    cat.getCode(),
                    cat.getName(),
                    cat.getValues()
                            .stream()
                            .filter(CatValue::isActive)   // optional
                            .map(value -> new CatValuesDTO(
                                    value.getId(),
                                    value.getValue()
                            ))
                            .toList()
            ))
            .toList();
}


    //  CREATE CATEGORY
    public Cat createCategory(Cat cat) {

        if (cat.getCode() == null || cat.getCode().isBlank()) {
            throw new RuntimeException("Category code is required");
        }

        if (cat.getName() == null || cat.getName().isBlank()) {
            throw new RuntimeException("Category name is required");
        }

         if (cat.getCreatedBy() == null || cat.getCreatedBy().isBlank()) {
             throw new RuntimeException("Category CreatedBy is required");
         }

        if (categoryRepo.existsByCode(cat.getCode())) {
            throw new RuntimeException("Category with this code already exists");
        }

        cat.setActive(true);
        return categoryRepo.save(cat);
    }



    //  GET PAGED VALUES BY CATEGORY ID (USED BY FRONTEND)
    public Page<CatValue> getCategoryValuesPaged(Long id, int page, int size) {
        return valueRepo.findByCatIdAndActiveTrue(
                id,
                PageRequest.of(page, size)
        );
    }



    //  ADD VALUE USING CATEGORY ID (USED BY FRONTEND)
    public void addValueToCategory(Long id, String value) {

        Cat category = categoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        CatValue cv = new CatValue();
        cv.setValue(value);
        cv.setCat(category);
        cv.setActive(true);

        valueRepo.save(cv);
    }

    //  SOFT DELETE VALUE
    public void disableCategoryValue(Long valueId) {
        CatValue cv = valueRepo.findById(valueId)
                .orElseThrow(() -> new RuntimeException("Category value not found"));

        cv.setActive(false);
        valueRepo.save(cv);
    }

    public void deleteCategory(Long id) {
        if (categoryRepo.existsById(id)) {
            categoryRepo.deleteById(id);
        }
    }

    public void updateCategory(Long id, Cat cat) {
        if (categoryRepo.existsById(id)) {
            categoryRepo.save(cat);
        }
    }
}
