package com.example.eggs.dto;

import java.time.LocalDate;

public class DanGaDto {

    private Long id;
    private Long traiGaId;
    private String tenDan;
    private LocalDate ngayBatDau;
    private Integer soLuongBanDau;
    private String ghiChu;

    public DanGaDto() {
    }

    public DanGaDto(Long id, Long traiGaId, String tenDan, LocalDate ngayBatDau, Integer soLuongBanDau, String ghiChu) {
        this.id = id;
        this.traiGaId = traiGaId;
        this.tenDan = tenDan;
        this.ngayBatDau = ngayBatDau;
        this.soLuongBanDau = soLuongBanDau;
        this.ghiChu = ghiChu;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTraiGaId() {
        return traiGaId;
    }

    public void setTraiGaId(Long traiGaId) {
        this.traiGaId = traiGaId;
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
