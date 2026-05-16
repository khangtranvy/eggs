package com.example.eggs.repository;

import com.example.eggs.entity.TraiGa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TraiGaRepository extends JpaRepository<TraiGa, Long> {
    Page<TraiGa> findByTenTraiContainingIgnoreCaseOrDiaChiContainingIgnoreCase(String tenTrai, String diaChi, Pageable pageable);
}
