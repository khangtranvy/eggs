package com.example.eggs.api;

import com.example.eggs.dto.ApiResponse;
import com.example.eggs.dto.TraiGaDto;
import com.example.eggs.dto.TraiGaRequest;
import com.example.eggs.service.TraiGaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api/trai-ga")
@CrossOrigin(origins = "http://localhost:8081")
public class TraiGaController {

    private final TraiGaService traiGaService;

    public TraiGaController(TraiGaService traiGaService) {
        this.traiGaService = traiGaService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TraiGaDto>> getById(@PathVariable Long id) {
        TraiGaDto traiGa = traiGaService.getById(id);
        ApiResponse<TraiGaDto> response = ApiResponse.success(200, "Chi tiết trại gà", traiGa);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<TraiGaDto>>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search
    ) {
        Page<TraiGaDto> result = traiGaService.list(search, PageRequest.of(page, size));
        ApiResponse<Page<TraiGaDto>> response = ApiResponse.success(200, "Danh sách trại gà", result);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TraiGaDto>> create(@Valid @RequestBody TraiGaRequest request) {
        TraiGaDto created = traiGaService.create(request);
        ApiResponse<TraiGaDto> response = ApiResponse.success(201, "Tạo trại gà thành công", created);
        return ResponseEntity.status(201).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TraiGaDto>> update(
            @PathVariable Long id,
            @Valid @RequestBody TraiGaRequest request
    ) {
        TraiGaDto updated = traiGaService.update(id, request);
        ApiResponse<TraiGaDto> response = ApiResponse.success(200, "Cập nhật trại gà thành công", updated);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        traiGaService.delete(id);
        ApiResponse<Void> response = ApiResponse.success(200, "Xóa trại gà thành công", null);
        return ResponseEntity.ok(response);
    }
}
