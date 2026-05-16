package com.example.eggs.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class LoTrungRequest {

    @NotNull(message = "ID đàn gà không được để trống")
    private Long danGaId;

    @JsonFormat(pattern = "yyyy/MM/dd")
    @NotNull(message = "Ngày thu không được để trống")
    private LocalDate ngayThu;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 0, message = "Số lượng phải lớn hơn hoặc bằng 0")
    private Integer soLuong;

    public LoTrungRequest() {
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
}
