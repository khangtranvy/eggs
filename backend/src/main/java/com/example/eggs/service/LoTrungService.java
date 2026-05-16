package com.example.eggs.service;

import com.example.eggs.dto.LoTrungDto;
import com.example.eggs.dto.LoTrungReportDto;
import com.example.eggs.dto.LoTrungRequest;
import com.example.eggs.dto.LoTrungAgeReportDto;
import com.example.eggs.entity.DanGa;
import com.example.eggs.entity.LoTrung;
import com.example.eggs.entity.NguoiDung;
import com.example.eggs.entity.NguoiDungTraiGa;
import com.example.eggs.repository.BanTrungRepository;
import com.example.eggs.repository.DanGaRepository;
import com.example.eggs.repository.LoTrungRepository;
import com.example.eggs.repository.NguoiDungRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class LoTrungService {

    private final LoTrungRepository loTrungRepository;
    private final DanGaRepository danGaRepository;
    private final BanTrungRepository banTrungRepository;
    private final NguoiDungRepository nguoiDungRepository;

    public LoTrungService(LoTrungRepository loTrungRepository,
                          DanGaRepository danGaRepository,
                          BanTrungRepository banTrungRepository,
                          NguoiDungRepository nguoiDungRepository) {
        this.loTrungRepository = loTrungRepository;
        this.danGaRepository = danGaRepository;
        this.banTrungRepository = banTrungRepository;
        this.nguoiDungRepository = nguoiDungRepository;
    }

    public LoTrungDto getById(Long id) {
        LoTrung loTrung = loTrungRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Lô trứng không tồn tại"));
        return toDto(loTrung);
    }

    public Page<LoTrungDto> list(Long danGaId, Pageable pageable) {
        Page<LoTrung> page = (danGaId == null)
                ? loTrungRepository.findAll(pageable)
                : loTrungRepository.findByDanGaId(danGaId, pageable);
        return page.map(this::toDto);
    }

    public LoTrungDto create(LoTrungRequest request) {
        DanGa danGa = danGaRepository.findById(request.getDanGaId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Đàn gà không tồn tại"));

        LoTrung loTrung = new LoTrung();
        loTrung.setDanGa(danGa);
        loTrung.setNgayThu(request.getNgayThu());
        loTrung.setSoLuong(request.getSoLuong());

        return toDto(loTrungRepository.save(loTrung));
    }

    public LoTrungDto update(Long id, LoTrungRequest request) {
        LoTrung loTrung = loTrungRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Lô trứng không tồn tại"));

        if (!loTrung.getDanGa().getId().equals(request.getDanGaId())) {
            DanGa danGa = danGaRepository.findById(request.getDanGaId())
                    .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Đàn gà không tồn tại"));
            loTrung.setDanGa(danGa);
        }

        loTrung.setNgayThu(request.getNgayThu());
        loTrung.setSoLuong(request.getSoLuong());

        return toDto(loTrungRepository.save(loTrung));
    }

    public void delete(Long id) {
        if (!loTrungRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Lô trứng không tồn tại");
        }
        loTrungRepository.deleteById(id);
    }

    public List<LoTrungReportDto> reportByCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        NguoiDung nguoiDung = nguoiDungRepository.findByTenDangNhap(username)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Người dùng không tồn tại"));

        Set<Long> traiGaIds = nguoiDung.getRoles().stream()
                .map(NguoiDungTraiGa::getTraiGa)
                .filter(traiGa -> traiGa != null && traiGa.getId() != null)
                .map(traiGa -> traiGa.getId())
                .collect(Collectors.toSet());

        if (traiGaIds.isEmpty()) {
            return new ArrayList<>();
        }

        List<LoTrung> loTrungList = loTrungRepository.findByDanGaTraiGaIdIn(new ArrayList<>(traiGaIds));
        Map<Integer, LoTrungReportDto> reportMap = new HashMap<>();

        for (LoTrung loTrung : loTrungList) {
            if (loTrung.getNgayThu() == null) {
                continue;
            }
            int tuoiTrung = (int) ChronoUnit.DAYS.between(loTrung.getNgayThu(), LocalDate.now());
            LoTrungReportDto report = reportMap.computeIfAbsent(tuoiTrung, age -> new LoTrungReportDto(age, 0, 0L, new ArrayList<>()));

            report.setSoLuong(report.getSoLuong() + (loTrung.getSoLuong() != null ? loTrung.getSoLuong() : 0));
            report.getLoTrungIds().add(loTrung.getId());
            Long soldAmount = banTrungRepository.sumSoLuongByLoTrungId(loTrung.getId());
            report.setSoLuongDaBan(report.getSoLuongDaBan() + (soldAmount != null ? soldAmount : 0L));
        }

        return reportMap.values().stream()
                .sorted((a, b) -> a.getTuoiTrung().compareTo(b.getTuoiTrung()))
                .collect(Collectors.toList());
    }

    public LoTrungAgeReportDto reportByDanGa(Long danGaId) {
        List<LoTrung> loTrungList = loTrungRepository.findByDanGaId(danGaId);

        long tongSoLuong = 0L;
        long tongDaBan = 0L;
        long tuan1 = 0L;
        long tuan2 = 0L;
        long tuan3 = 0L;
        long hon3 = 0L;

        LocalDate now = LocalDate.now();

        for (LoTrung lo : loTrungList) {
            Integer sl = lo.getSoLuong() != null ? lo.getSoLuong() : 0;
            tongSoLuong += sl;
            Long sold = banTrungRepository.sumSoLuongByLoTrungId(lo.getId());
            tongDaBan += sold != null ? sold : 0L;

            if (lo.getNgayThu() != null) {
                int ageDays = (int) ChronoUnit.DAYS.between(lo.getNgayThu(), now);
                if (ageDays < 7) {
                    tuan1 += sl;
                } else if (ageDays < 14) {
                    tuan2 += sl;
                } else if (ageDays < 21) {
                    tuan3 += sl;
                } else {
                    hon3 += sl;
                }
            }
        }

        long chuaBan = tongSoLuong - tongDaBan;

        return new LoTrungAgeReportDto(danGaId, tongSoLuong, tongDaBan, chuaBan, tuan1, tuan2, tuan3, hon3);
    }

    private LoTrungDto toDto(LoTrung entity) {
        Long loTrungId = entity.getId();
        DanGa danGa = entity.getDanGa();

        // Tính tuổi trứng
        LocalDate ngayThu = entity.getNgayThu();
        LocalDate ngayHienTai = LocalDate.now();
        int tuoiTrung = ngayThu != null ? (int) ChronoUnit.DAYS.between(ngayThu, ngayHienTai) : 0;

        // Lấy tên trại và tên đàn
        String tenTrai = danGa != null && danGa.getTraiGa() != null ? danGa.getTraiGa().getTenTrai() : null;
        String tenDan = danGa != null ? danGa.getTenDan() : null;

        // Tính số lượng đã bán
        Long soLuongDaBan = banTrungRepository.sumSoLuongByLoTrungId(loTrungId);

        return new LoTrungDto(
                entity.getId(),
                entity.getDanGa() != null ? entity.getDanGa().getId() : null,
                entity.getNgayThu(),
                entity.getSoLuong(),
                tuoiTrung,
                tenTrai,
                tenDan,
                soLuongDaBan != null ? soLuongDaBan : 0L
        );
    }
}
