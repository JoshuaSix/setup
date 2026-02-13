package com.josh.setup.repository;

import com.josh.setup.model.CatValue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CatValueRepository extends JpaRepository<CatValue, Long> {

    Page<CatValue> findByCatIdAndActiveTrue(Long catId, Pageable pageable);
}

