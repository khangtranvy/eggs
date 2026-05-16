package com.example.eggs.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "lo_trung")
public class LoTrung {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dan_ga_id")
    private DanGa danGa;

    @Column(name = "ngay_thu")
    private LocalDate ngayThu;

    @Column(name = "so_luong")
    private Integer soLuong;

    public LoTrung() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public DanGa getDanGa() {
        return danGa;
    }

    public void setDanGa(DanGa danGa) {
        this.danGa = danGa;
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
