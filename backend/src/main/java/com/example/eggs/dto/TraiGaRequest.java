package com.example.eggs.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TraiGaRequest {

    @NotBlank(message = "Tên trại không được để trống")
    @Size(max = 100, message = "Tên trại tối đa 100 ký tự")
    private String tenTrai;

    @NotBlank(message = "Địa chỉ không được để trống")
    @Size(max = 255, message = "Địa chỉ tối đa 255 ký tự")
    private String diaChi;

    public TraiGaRequest() {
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
}
