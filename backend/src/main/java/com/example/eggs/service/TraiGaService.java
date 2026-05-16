package com.example.eggs.service;

import com.example.eggs.dto.TraiGaDto;
import com.example.eggs.dto.TraiGaRequest;
import com.example.eggs.entity.TraiGa;
import com.example.eggs.repository.DanGaRepository;
import com.example.eggs.repository.LoTrungRepository;
import com.example.eggs.repository.TraiGaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.function.Function;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class TraiGaService {

    private final TraiGaRepository traiGaRepository;
    private final DanGaRepository danGaRepository;
    private final LoTrungRepository loTrungRepository;

    public TraiGaService(TraiGaRepository traiGaRepository, DanGaRepository danGaRepository, LoTrungRepository loTrungRepository) {
        this.traiGaRepository = traiGaRepository;
        this.danGaRepository = danGaRepository;
        this.loTrungRepository = loTrungRepository;
    }

    public TraiGaDto getById(Long id) {
        TraiGa traiGa = traiGaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Trại gà không tồn tại"));
        return toDto(traiGa);
    }

    public Page<TraiGaDto> list(String search, Pageable pageable) {
        Page<TraiGa> page = (search == null || search.isBlank())
                ? traiGaRepository.findAll(pageable)
                : traiGaRepository.findByTenTraiContainingIgnoreCaseOrDiaChiContainingIgnoreCase(search, search, pageable);
        return page.map(this::toDto);
    }

    public TraiGaDto create(TraiGaRequest request) {
        TraiGa traiGa = new TraiGa();
        traiGa.setTenTrai(request.getTenTrai().trim());
        traiGa.setDiaChi(request.getDiaChi().trim());
        return toDto(traiGaRepository.save(traiGa));
    }

    public TraiGaDto update(Long id, TraiGaRequest request) {
        TraiGa traiGa = traiGaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Trại gà không tồn tại"));
        traiGa.setTenTrai(request.getTenTrai().trim());
        traiGa.setDiaChi(request.getDiaChi().trim());
        return toDto(traiGaRepository.save(traiGa));
    }

    public void delete(Long id) {
        if (!traiGaRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Trại gà không tồn tại");
        }
        traiGaRepository.deleteById(id);
    }

    private TraiGaDto toDto(TraiGa entity) {
        Long traiGaId = entity.getId();
        long soLuongDan = danGaRepository.countByTraiGaId(traiGaId);
        Long soLuongTrung = loTrungRepository.sumSoLuongByTraiGaId(traiGaId);
        return new TraiGaDto(
                entity.getId(),
                entity.getTenTrai(),
                entity.getDiaChi(),
                entity.getNgayTao(),
                (int) soLuongDan,
                soLuongTrung != null ? soLuongTrung : 0L
        );
    }
}
