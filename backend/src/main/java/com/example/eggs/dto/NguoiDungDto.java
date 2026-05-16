package com.example.eggs.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

public class NguoiDungDto {

    private Long id;
    private String tenDangNhap;
    private String hoTen;
    private String soDienThoai;
    private LocalDateTime ngayTao;
    private Set<RoleDto> roles;
    private List<FarmDto> farms;

    public NguoiDungDto() {
    }

    public NguoiDungDto(Long id, String tenDangNhap, String hoTen, String soDienThoai, LocalDateTime ngayTao, Set<RoleDto> roles, List<FarmDto> farms) {
        this.id = id;
        this.tenDangNhap = tenDangNhap;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.ngayTao = ngayTao;
        this.roles = roles;
        this.farms = farms;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public void setTenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public LocalDateTime getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(LocalDateTime ngayTao) {
        this.ngayTao = ngayTao;
    }

    public Set<RoleDto> getRoles() {
        return roles;
    }

    public void setRoles(Set<RoleDto> roles) {
        this.roles = roles;
    }

    public List<FarmDto> getFarms() {
        return farms;
    }

    public void setFarms(List<FarmDto> farms) {
        this.farms = farms;
    }
}
