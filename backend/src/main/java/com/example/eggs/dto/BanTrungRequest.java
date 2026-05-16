package com.example.eggs.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public class BanTrungRequest {

    @NotNull(message = "ID lô trứng không được để trống")
    private Long loTrungId;

    @NotNull(message = "Ngày bán không được để trống")
    @JsonFormat(pattern = "yyyy/MM/dd")
    private LocalDate ngayBan;

    @NotNull(message = "Số lượng không được để trống")
    @DecimalMin(value = "0", message = "Số lượng phải lớn hơn hoặc bằng 0")
    private Integer soLuong;

    @NotNull(message = "Giá bán không được để trống")
    @DecimalMin(value = "0", message = "Giá phải lớn hơn hoặc bằng 0")
    private BigDecimal gia;

    public BanTrungRequest() {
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
