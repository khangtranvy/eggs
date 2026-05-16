package com.example.eggs.repository;

import com.example.eggs.entity.NguoiDung;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NguoiDungRepository extends JpaRepository<NguoiDung, Long> {
    Optional<NguoiDung> findByTenDangNhap(String tenDangNhap);
    Page<NguoiDung> findByTenDangNhapContainingIgnoreCaseOrHoTenContainingIgnoreCase(String tenDangNhap, String hoTen, Pageable pageable);
}
