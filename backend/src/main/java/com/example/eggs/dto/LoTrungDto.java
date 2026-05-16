package com.example.eggs.dto;

import java.time.LocalDate;

public class LoTrungDto {

    private Long id;
    private Long danGaId;
    private LocalDate ngayThu;
    private Integer soLuong;
    private Integer tuoiTrung;
    private String tenTrai;
    private String tenDan;
    private Long soLuongDaBan;

    public LoTrungDto() {
    }

    public LoTrungDto(Long id, Long danGaId, LocalDate ngayThu, Integer soLuong, Integer tuoiTrung, String tenTrai, String tenDan, Long soLuongDaBan) {
        this.id = id;
        this.danGaId = danGaId;
        this.ngayThu = ngayThu;
        this.soLuong = soLuong;
        this.tuoiTrung = tuoiTrung;
        this.tenTrai = tenTrai;
        this.tenDan = tenDan;
        this.soLuongDaBan = soLuongDaBan;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getDanGaId() {
        return danGaId;
    }

    public void setDanGaId(Long danGaId) {
        this.danGaId = danGaId;
    }

    public LocalDate getNgayThu() {
        return ngayThu;
    }

    public void setNgayThu(LocalDate ngayThu) {
        this.ngayThu = ngayThu;
    }

    public Integer getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(Integer soLuong) {
        this.soLuong = soLuong;
    }

    public Integer getTuoiTrung() {
        return tuoiTrung;
    }

    public void setTuoiTrung(Integer tuoiTrung) {
        this.tuoiTrung = tuoiTrung;
    }

    public String getTenTrai() {
        return tenTrai;
    }

    public void setTenTrai(String tenTrai) {
        this.tenTrai = tenTrai;
    }

    public String getTenDan() {
        return tenDan;
    }

    public void setTenDan(String tenDan) {
        this.tenDan = tenDan;
    }

    public Long getSoLuongDaBan() {
        return soLuongDaBan;
    }

    public void setSoLuongDaBan(Long soLuongDaBan) {
        this.soLuongDaBan = soLuongDaBan;
    }
}
