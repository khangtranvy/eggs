package com.example.eggs.service;

import com.example.eggs.dto.DanGaDto;
import com.example.eggs.dto.DanGaRequest;
import com.example.eggs.entity.DanGa;
import com.example.eggs.entity.TraiGa;
import com.example.eggs.repository.DanGaRepository;
import com.example.eggs.repository.TraiGaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class DanGaService {

    private final DanGaRepository danGaRepository;
    private final TraiGaRepository traiGaRepository;

    public DanGaService(DanGaRepository danGaRepository, TraiGaRepository traiGaRepository) {
        this.danGaRepository = danGaRepository;
        this.traiGaRepository = traiGaRepository;
    }

    public DanGaDto getById(Long id) {
        DanGa danGa = danGaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Đàn gà không tồn tại"));
        return toDto(danGa);
    }

    public Page<DanGaDto> list(String search, Long traiGaId, Pageable pageable) {
        Page<DanGa> page;
        if (traiGaId != null) {
            // Nếu có traiGaId, tìm theo trại gà (và có thể search trong kết quả)
            page = danGaRepository.findByTraiGaId(traiGaId, pageable);
            // Nếu có search, filter client-side (đơn giản hóa)
            if (search != null && !search.isBlank()) {
                List<DanGa> filteredContent = page.getContent().stream()
                    .filter(danGa -> danGa.getTenDan().toLowerCase().contains(search.toLowerCase()))
                    .collect(Collectors.toList());
                page = new PageImpl<>(filteredContent, pageable, filteredContent.size());
            }
        } else {
            // Nếu không có traiGaId, tìm tất cả
            page = (search == null || search.isBlank())
                    ? danGaRepository.findAll(pageable)
                    : danGaRepository.findByTenDanContainingIgnoreCase(search, pageable);
        }
        return page.map(this::toDto);
    }

    public DanGaDto create(DanGaRequest request) {
        TraiGa traiGa = traiGaRepository.findById(request.getTraiGaId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Trại gà không tồn tại"));

        DanGa danGa = new DanGa();
        danGa.setTraiGa(traiGa);
        danGa.setTenDan(request.getTenDan().trim());
        danGa.setNgayBatDau(request.getNgayBatDau());
        danGa.setSoLuongBanDau(request.getSoLuongBanDau());
        danGa.setGhiChu(request.getGhiChu());

        return toDto(danGaRepository.save(danGa));
    }

    public DanGaDto update(Long id, DanGaRequest request) {
        DanGa danGa = danGaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Đàn gà không tồn tại"));

        if (!danGa.getTraiGa().getId().equals(request.getTraiGaId())) {
            TraiGa traiGa = traiGaRepository.findById(request.getTraiGaId())
                    .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Trại gà không tồn tại"));
            danGa.setTraiGa(traiGa);
        }

        danGa.setTenDan(request.getTenDan().trim());
        danGa.setNgayBatDau(request.getNgayBatDau());
        danGa.setSoLuongBanDau(request.getSoLuongBanDau());
        danGa.setGhiChu(request.getGhiChu());

        return toDto(danGaRepository.save(danGa));
    }

    public void delete(Long id) {
        if (!danGaRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Đàn gà không tồn tại");
        }
        danGaRepository.deleteById(id);
    }

    private DanGaDto toDto(DanGa entity) {
        return new DanGaDto(
                entity.getId(),
                entity.getTraiGa() != null ? entity.getTraiGa().getId() : null,
                entity.getTenDan(),
                entity.getNgayBatDau(),
                entity.getSoLuongBanDau(),
                entity.getGhiChu()
        );
    }
}
