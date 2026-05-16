package com.example.eggs.repository;

import com.example.eggs.entity.DanGa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DanGaRepository extends JpaRepository<DanGa, Long> {
    Page<DanGa> findByTenDanContainingIgnoreCase(String tenDan, Pageable pageable);
    Page<DanGa> findByTraiGaId(Long traiGaId, Pageable pageable);

    long countByTraiGaId(Long traiGaId);
}
