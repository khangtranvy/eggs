package com.example.eggs.dto;

import java.util.List;

public class LoTrungReportDto {

    private Integer tuoiTrung;
    private Integer soLuong;
    private Long soLuongDaBan;
    private List<Long> loTrungIds;

    public LoTrungReportDto() {
    }

    public LoTrungReportDto(Integer tuoiTrung, Integer soLuong, Long soLuongDaBan, List<Long> loTrungIds) {
        this.tuoiTrung = tuoiTrung;
        this.soLuong = soLuong;
        this.soLuongDaBan = soLuongDaBan;
        this.loTrungIds = loTrungIds;
    }

    public Integer getTuoiTrung() {
        return tuoiTrung;
    }

    public void setTuoiTrung(Integer tuoiTrung) {
        this.tuoiTrung = tuoiTrung;
    }

    public Integer getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(Integer soLuong) {
        this.soLuong = soLuong;
    }

    public Long getSoLuongDaBan() {
        return soLuongDaBan;
    }

    public void setSoLuongDaBan(Long soLuongDaBan) {
        this.soLuongDaBan = soLuongDaBan;
    }

    public List<Long> getLoTrungIds() {
        return loTrungIds;
    }

    public void setLoTrungIds(List<Long> loTrungIds) {
        this.loTrungIds = loTrungIds;
    }
}
