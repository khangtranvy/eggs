package com.example.eggs.api;

import com.example.eggs.dto.ApiResponse;
import com.example.eggs.dto.DanGaDto;
import com.example.eggs.dto.DanGaRequest;
import com.example.eggs.service.DanGaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dan-ga")
@CrossOrigin(origins = "http://localhost:8081")
public class DanGaController {

    private final DanGaService danGaService;

    public DanGaController(DanGaService danGaService) {
        this.danGaService = danGaService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DanGaDto>> getById(@PathVariable Long id) {
        DanGaDto danGa = danGaService.getById(id);
        ApiResponse<DanGaDto> response = ApiResponse.success(200, "Chi tiết đàn gà", danGa);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<DanGaDto>>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long traiGaId
    ) {
        Page<DanGaDto> result = danGaService.list(search, traiGaId, PageRequest.of(page, size));
        ApiResponse<Page<DanGaDto>> response = ApiResponse.success(200, "Danh sách đàn gà", result);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DanGaDto>> create(@Valid @RequestBody DanGaRequest request) {
        DanGaDto created = danGaService.create(request);
        ApiResponse<DanGaDto> response = ApiResponse.success(201, "Tạo đàn gà thành công", created);
        return ResponseEntity.status(201).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DanGaDto>> update(
            @PathVariable Long id,
            @Valid @RequestBody DanGaRequest request
    ) {
        DanGaDto updated = danGaService.update(id, request);
        ApiResponse<DanGaDto> response = ApiResponse.success(200, "Cập nhật đàn gà thành công", updated);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        danGaService.delete(id);
        ApiResponse<Void> response = ApiResponse.success(200, "Xóa đàn gà thành công", null);
        return ResponseEntity.ok(response);
    }
}
