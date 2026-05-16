package com.example.eggs.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "dan_ga")
public class DanGa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trai_ga_id")
    private TraiGa traiGa;

    @Column(name = "ten_dan", length = 100)
    private String tenDan;

    @Column(name = "ngay_bat_dau")
    private LocalDate ngayBatDau;

    @Column(name = "so_luong_ban_dau")
    private Integer soLuongBanDau;

    @Column(name = "ghi_chu", columnDefinition = "TEXT")
    private String ghiChu;

    public DanGa() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TraiGa getTraiGa() {
        return traiGa;
    }

    public void setTraiGa(TraiGa traiGa) {
        this.traiGa = traiGa;
    }

    public String getTenDan() {
        return tenDan;
    }

    public void setTenDan(String tenDan) {
        this.tenDan = tenDan;
    }

    public LocalDate getNgayBatDau() {
        return ngayBatDau;
    }

    public void setNgayBatDau(LocalDate ngayBatDau) {
        this.ngayBatDau = ngayBatDau;
    }

    public Integer getSoLuongBanDau() {
        return soLuongBanDau;
    }

    public void setSoLuongBanDau(Integer soLuongBanDau) {
        this.soLuongBanDau = soLuongBanDau;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }
}
