package com.example.eggs.api;

import com.example.eggs.dto.ApiResponse;
import com.example.eggs.dto.BanTrungDto;
import com.example.eggs.dto.BanTrungRequest;
import com.example.eggs.service.BanTrungService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api/ban-trung")
@CrossOrigin(origins = "http://localhost:8081")
public class BanTrungController {

    private final BanTrungService banTrungService;

    public BanTrungController(BanTrungService banTrungService) {
        this.banTrungService = banTrungService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BanTrungDto>> getById(@PathVariable Long id) {
        BanTrungDto banTrung = banTrungService.getById(id);
        ApiResponse<BanTrungDto> response = ApiResponse.success(200, "Chi tiết bán trứng", banTrung);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<BanTrungDto>>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long loTrungId
    ) {
        Page<BanTrungDto> result = banTrungService.list(loTrungId, PageRequest.of(page, size));
        ApiResponse<Page<BanTrungDto>> response = ApiResponse.success(200, "Danh sách bán trứng", result);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BanTrungDto>> create(@Valid @RequestBody BanTrungRequest request) {
        BanTrungDto created = banTrungService.create(request);
        ApiResponse<BanTrungDto> response = ApiResponse.success(201, "Tạo bán trứng thành công", created);
        return ResponseEntity.status(201).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BanTrungDto>> update(
            @PathVariable Long id,
            @Valid @RequestBody BanTrungRequest request
    ) {
        BanTrungDto updated = banTrungService.update(id, request);
        ApiResponse<BanTrungDto> response = ApiResponse.success(200, "Cập nhật bán trứng thành công", updated);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        banTrungService.delete(id);
        ApiResponse<Void> response = ApiResponse.success(200, "Xóa bán trứng thành công", null);
        return ResponseEntity.ok(response);
    }
}
