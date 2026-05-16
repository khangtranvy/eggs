package com.example.eggs.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class BanTrungDto {

    private Long id;
    private Long loTrungId;
    private LocalDate ngayBan;
    private Integer soLuong;
    private BigDecimal gia;

    public BanTrungDto() {
    }

    public BanTrungDto(Long id, Long loTrungId, LocalDate ngayBan, Integer soLuong, BigDecimal gia) {
        this.id = id;
        this.loTrungId = loTrungId;
        this.ngayBan = ngayBan;
        this.soLuong = soLuong;
        this.gia = gia;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getLoTrungId() {
        return loTrungId;
    }

    public void setLoTrungId(Long loTrungId) {
        this.loTrungId = loTrungId;
    }

    public LocalDate getNgayBan() {
        return ngayBan;
    }

    public void setNgayBan(LocalDate ngayBan) {
        this.ngayBan = ngayBan;
    }

    public Integer getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(Integer soLuong) {
        this.soLuong = soLuong;
    }

    public BigDecimal getGia() {
        return gia;
    }

    public void setGia(BigDecimal gia) {
        this.gia = gia;
    }
}
