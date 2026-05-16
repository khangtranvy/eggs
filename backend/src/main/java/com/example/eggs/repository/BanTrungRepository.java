package com.example.eggs.repository;

import com.example.eggs.entity.BanTrung;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BanTrungRepository extends JpaRepository<BanTrung, Long> {

    Page<BanTrung> findByLoTrungId(Long loTrungId, Pageable pageable);

    @Query("select coalesce(sum(b.soLuong), 0) from BanTrung b where b.loTrung.id = :loTrungId")
    Long sumSoLuongByLoTrungId(@Param("loTrungId") Long loTrungId);
}
