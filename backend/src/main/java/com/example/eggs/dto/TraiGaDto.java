package com.example.eggs.dto;

import java.time.LocalDateTime;

public class TraiGaDto {

    private Long id;
    private String tenTrai;
    private String diaChi;
    private LocalDateTime ngayTao;
    private Integer soLuongDan;
    private Long soLuongTrung;

    public TraiGaDto() {
    }

    public TraiGaDto(Long id, String tenTrai, String diaChi, LocalDateTime ngayTao, Integer soLuongDan, Long soLuongTrung) {
        this.id = id;
        this.tenTrai = tenTrai;
        this.diaChi = diaChi;
        this.ngayTao = ngayTao;
        this.soLuongDan = soLuongDan;
        this.soLuongTrung = soLuongTrung;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTenTrai() {
        return tenTrai;
    }

    public void setTenTrai(String tenTrai) {
        this.tenTrai = tenTrai;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public LocalDateTime getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(LocalDateTime ngayTao) {
        this.ngayTao = ngayTao;
    }

    public Integer getSoLuongDan() {
        return soLuongDan;
    }

    public void setSoLuongDan(Integer soLuongDan) {
        this.soLuongDan = soLuongDan;
    }

    public Long getSoLuongTrung() {
        return soLuongTrung;
    }

    public void setSoLuongTrung(Long soLuongTrung) {
        this.soLuongTrung = soLuongTrung;
    }
}
