package com.example.eggs.dto;

public class FarmDto {

    private Long id;
    private String tenTrai;
    private String diaChi;
    private String vaiTro;

    public FarmDto() {
    }

    public FarmDto(Long id, String tenTrai, String diaChi, String vaiTro) {
        this.id = id;
        this.tenTrai = tenTrai;
        this.diaChi = diaChi;
        this.vaiTro = vaiTro;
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

    public String getVaiTro() {
        return vaiTro;
    }

    public void setVaiTro(String vaiTro) {
        this.vaiTro = vaiTro;
    }
}
