package com.example.eggs.repository;

import com.example.eggs.entity.LoTrung;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LoTrungRepository extends JpaRepository<LoTrung, Long> {
    Page<LoTrung> findByDanGaId(Long danGaId, Pageable pageable);
    List<LoTrung> findByDanGaId(Long danGaId);

    List<LoTrung> findByDanGaTraiGaIdIn(List<Long> traiGaIds);

    @Query("select coalesce(sum(l.soLuong), 0) from LoTrung l where l.danGa.traiGa.id = :traiGaId")
    Long sumSoLuongByTraiGaId(@Param("traiGaId") Long traiGaId);
}
