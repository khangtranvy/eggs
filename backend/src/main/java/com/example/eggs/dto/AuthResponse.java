package com.example.eggs.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

public class AuthResponse {

    private Long id;
    private String username;
    private String hoTen;
    private String soDienThoai;
    private LocalDateTime ngayTao;
    private Set<RoleDto> roles;
    private List<FarmDto> farms;
    private String token;

    public AuthResponse() {
    }

    public AuthResponse(Long id, String username, String hoTen, String soDienThoai, LocalDateTime ngayTao, Set<RoleDto> roles, List<FarmDto> farms) {
        this.id = id;
        this.username = username;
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
