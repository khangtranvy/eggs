package com.example.eggs.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class DanGaRequest {

    @NotNull(message = "ID trại gà không được để trống")
    private Long traiGaId;

    @NotBlank(message = "Tên đàn không được để trống")
    @Size(max = 100, message = "Tên đàn tối đa 100 ký tự")
    private String tenDan;

    @JsonFormat(pattern = "yyyy/MM/dd")
    private LocalDate ngayBatDau;

    private Integer soLuongBanDau;

    @Size(max = 500, message = "Ghi chú tối đa 500 ký tự")
    private String ghiChu;

    public DanGaRequest() {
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
