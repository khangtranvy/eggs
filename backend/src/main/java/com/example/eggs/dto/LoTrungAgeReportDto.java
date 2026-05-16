package com.example.eggs.dto;

public class LoTrungAgeReportDto {

    private Long danGaId;
    private Long tongSoLuong;
    private Long soLuongDaBan;
    private Long soLuongChuaBan;
    private Long tuan1; // <7 days
    private Long tuan2; // 7-13 days
    private Long tuan3; // 14-20 days
    private Long hon3Tuan; // >=21 days

    public LoTrungAgeReportDto() {
    }

    public LoTrungAgeReportDto(Long danGaId, Long tongSoLuong, Long soLuongDaBan, Long soLuongChuaBan, Long tuan1, Long tuan2, Long tuan3, Long hon3Tuan) {
        this.danGaId = danGaId;
        this.tongSoLuong = tongSoLuong;
        this.soLuongDaBan = soLuongDaBan;
        this.soLuongChuaBan = soLuongChuaBan;
        this.tuan1 = tuan1;
        this.tuan2 = tuan2;
        this.tuan3 = tuan3;
        this.hon3Tuan = hon3Tuan;
    }

    public Long getDanGaId() {
        return danGaId;
    }

    public void setDanGaId(Long danGaId) {
        this.danGaId = danGaId;
    }

    public Long getTongSoLuong() {
        return tongSoLuong;
    }

    public void setTongSoLuong(Long tongSoLuong) {
        this.tongSoLuong = tongSoLuong;
    }

    public Long getSoLuongDaBan() {
        return soLuongDaBan;
    }

    public void setSoLuongDaBan(Long soLuongDaBan) {
        this.soLuongDaBan = soLuongDaBan;
    }

    public Long getSoLuongChuaBan() {
        return soLuongChuaBan;
    }

    public void setSoLuongChuaBan(Long soLuongChuaBan) {
        this.soLuongChuaBan = soLuongChuaBan;
    }

    public Long getTuan1() {
        return tuan1;
    }

    public void setTuan1(Long tuan1) {
        this.tuan1 = tuan1;
    }

    public Long getTuan2() {
        return tuan2;
    }

    public void setTuan2(Long tuan2) {
        this.tuan2 = tuan2;
    }

    public Long getTuan3() {
        return tuan3;
    }

    public void setTuan3(Long tuan3) {
        this.tuan3 = tuan3;
    }

    public Long getHon3Tuan() {
        return hon3Tuan;
    }

    public void setHon3Tuan(Long hon3Tuan) {
        this.hon3Tuan = hon3Tuan;
    }
}
