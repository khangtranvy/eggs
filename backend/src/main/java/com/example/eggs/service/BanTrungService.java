package com.example.eggs.service;

import com.example.eggs.dto.BanTrungDto;
import com.example.eggs.dto.BanTrungRequest;
import com.example.eggs.entity.BanTrung;
import com.example.eggs.entity.LoTrung;
import com.example.eggs.repository.BanTrungRepository;
import com.example.eggs.repository.LoTrungRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BanTrungService {

    private final BanTrungRepository banTrungRepository;
    private final LoTrungRepository loTrungRepository;

    public BanTrungService(BanTrungRepository banTrungRepository, LoTrungRepository loTrungRepository) {
        this.banTrungRepository = banTrungRepository;
        this.loTrungRepository = loTrungRepository;
    }

    public BanTrungDto getById(Long id) {
        BanTrung banTrung = banTrungRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bán trứng không tồn tại"));
        return toDto(banTrung);
    }

    public Page<BanTrungDto> list(Long loTrungId, Pageable pageable) {
        Page<BanTrung> page = (loTrungId == null)
                ? banTrungRepository.findAll(pageable)
                : banTrungRepository.findByLoTrungId(loTrungId, pageable);
        return page.map(this::toDto);
    }

    public BanTrungDto create(BanTrungRequest request) {
        LoTrung loTrung = loTrungRepository.findById(request.getLoTrungId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lô trứng không tồn tại"));

        validateAvailableQuantity(loTrung, request.getSoLuong(), null);

        BanTrung banTrung = new BanTrung();
        banTrung.setLoTrung(loTrung);
        banTrung.setNgayBan(request.getNgayBan());
        banTrung.setSoLuong(request.getSoLuong());
        banTrung.setGia(request.getGia());

        return toDto(banTrungRepository.save(banTrung));
    }

    public BanTrungDto update(Long id, BanTrungRequest request) {
        BanTrung banTrung = banTrungRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bán trứng không tồn tại"));

        if (!banTrung.getLoTrung().getId().equals(request.getLoTrungId())) {
            LoTrung loTrung = loTrungRepository.findById(request.getLoTrungId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lô trứng không tồn tại"));
            validateAvailableQuantity(loTrung, request.getSoLuong(), banTrung);
            banTrung.setLoTrung(loTrung);
        } else {
            validateAvailableQuantity(banTrung.getLoTrung(), request.getSoLuong(), banTrung);
        }

        banTrung.setNgayBan(request.getNgayBan());
        banTrung.setSoLuong(request.getSoLuong());
        banTrung.setGia(request.getGia());

        return toDto(banTrungRepository.save(banTrung));
    }

    private void validateAvailableQuantity(LoTrung loTrung, Integer requestedQuantity, BanTrung currentBanTrung) {
        int loTrungSoLuong = loTrung.getSoLuong() != null ? loTrung.getSoLuong() : 0;
        long soldSoFar = banTrungRepository.sumSoLuongByLoTrungId(loTrung.getId());
        if (currentBanTrung != null && currentBanTrung.getLoTrung().getId().equals(loTrung.getId()) && currentBanTrung.getSoLuong() != null) {
            soldSoFar -= currentBanTrung.getSoLuong();
        }

        int requested = requestedQuantity != null ? requestedQuantity : 0;
        long remaining = loTrungSoLuong - soldSoFar;
        if (requested > remaining) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    String.format("Không thể bán %d trứng. chỉ còn %d trứng trong lô.", requested, remaining));
        }
    }

    public void delete(Long id) {
        if (!banTrungRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Bán trứng không tồn tại");
        }
        banTrungRepository.deleteById(id);
    }

    private BanTrungDto toDto(BanTrung entity) {
        return new BanTrungDto(
                entity.getId(),
                entity.getLoTrung() != null ? entity.getLoTrung().getId() : null,
                entity.getNgayBan(),
                entity.getSoLuong(),
                entity.getGia()
        );
    }
}
