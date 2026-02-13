package com.josh.setup.repository;

import java.util.List;
import java.util.Optional;

import com.josh.setup.model.CatValue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.josh.setup.model.Cat;


public interface CategoryRepository extends JpaRepository<Cat, Long> {
    Optional<Cat> findByCode(String code);

    List<Cat> findByNameContainingIgnoreCaseAndActiveTrue(String name);

    boolean existsByCode(String code);

    Page<CatValue> findByNameContainingIgnoreCaseAndActiveTrue(
            String name,
            Pageable pageable
    );
}

