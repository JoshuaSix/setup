package com.josh.setup.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import com.josh.setup.model.CatValue;


public interface CategoryValueRepository
        extends JpaRepository<CatValue, Long> {

    List<CatValue> findByCat_CodeAndActiveTrue(String code);

    Page<CatValue> findByCatIdAndActiveTrue(Long id, PageRequest of);
}

