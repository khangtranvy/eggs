package com.example.eggs.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "ban_trung")
public class BanTrung {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lo_trung_id")
    private LoTrung loTrung;

    @Column(name = "ngay_ban")
    private LocalDate ngayBan;

    @Column(name = "so_luong")
    private Integer soLuong;

    @Column(name = "gia", precision = 10, scale = 2)
    private BigDecimal gia;

    public BanTrung() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LoTrung getLoTrung() {
        return loTrung;
    }

    public void setLoTrung(LoTrung loTrung) {
        this.loTrung = loTrung;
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
