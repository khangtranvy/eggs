package com.example.eggs.api;

import com.example.eggs.dto.ApiResponse;
import com.example.eggs.dto.LoTrungDto;
import com.example.eggs.dto.LoTrungReportDto;
import com.example.eggs.dto.LoTrungAgeReportDto;
import com.example.eggs.dto.LoTrungRequest;
import com.example.eggs.service.LoTrungService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/api/lo-trung")
public class LoTrungController {

    private final LoTrungService loTrungService;

    public LoTrungController(LoTrungService loTrungService) {
        this.loTrungService = loTrungService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LoTrungDto>> getById(@PathVariable Long id) {
        LoTrungDto loTrung = loTrungService.getById(id);
        ApiResponse<LoTrungDto> response = ApiResponse.success(200, "Chi tiết lô trứng", loTrung);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<LoTrungDto>>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long danGaId
    ) {
        Page<LoTrungDto> result = loTrungService.list(danGaId, PageRequest.of(page, size));
        ApiResponse<Page<LoTrungDto>> response = ApiResponse.success(200, "Danh sách lô trứng", result);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<LoTrungDto>> create(@Valid @RequestBody LoTrungRequest request) {
        LoTrungDto created = loTrungService.create(request);
        ApiResponse<LoTrungDto> response = ApiResponse.success(201, "Tạo lô trứng thành công", created);
        return ResponseEntity.status(201).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LoTrungDto>> update(
            @PathVariable Long id,
            @Valid @RequestBody LoTrungRequest request
    ) {
        LoTrungDto updated = loTrungService.update(id, request);
        ApiResponse<LoTrungDto> response = ApiResponse.success(200, "Cập nhật lô trứng thành công", updated);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        loTrungService.delete(id);
        ApiResponse<Void> response = ApiResponse.success(200, "Xóa lô trứng thành công", null);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/report")
    public ResponseEntity<ApiResponse<List<LoTrungReportDto>>> reportByCurrentUser() {
        List<LoTrungReportDto> report = loTrungService.reportByCurrentUser();
        ApiResponse<List<LoTrungReportDto>> response = ApiResponse.success(200, "Báo cáo lô trứng theo tuổi cho trại của người dùng", report);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/report/dan-ga/{danGaId}")
    public ResponseEntity<ApiResponse<LoTrungAgeReportDto>> reportByDanGa(@PathVariable Long danGaId) {
        LoTrungAgeReportDto report = loTrungService.reportByDanGa(danGaId);
        ApiResponse<LoTrungAgeReportDto> response = ApiResponse.success(200, "Báo cáo tuổi trứng theo đàn gà", report);
        return ResponseEntity.ok(response);
    }
}
