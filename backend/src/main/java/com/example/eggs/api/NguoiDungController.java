package com.example.eggs.api;

import com.example.eggs.dto.ApiResponse;
import com.example.eggs.dto.NguoiDungDto;
import com.example.eggs.dto.NguoiDungRequest;
import com.example.eggs.service.NguoiDungService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/api/nguoi-dung")
public class NguoiDungController {

    private final NguoiDungService nguoiDungService;

    public NguoiDungController(NguoiDungService nguoiDungService) {
        this.nguoiDungService = nguoiDungService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<NguoiDungDto>> getById(@PathVariable Long id) {
        NguoiDungDto nguoiDung = nguoiDungService.getById(id);
        ApiResponse<NguoiDungDto> response = ApiResponse.success(200, "Chi tiết người dùng", nguoiDung);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<NguoiDungDto>>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search
    ) {
        Page<NguoiDungDto> result = nguoiDungService.list(search, PageRequest.of(page, size));
        ApiResponse<Page<NguoiDungDto>> response = ApiResponse.success(200, "Danh sách người dùng", result);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<NguoiDungDto>> create(@Valid @RequestBody NguoiDungRequest request) {
        NguoiDungDto created = nguoiDungService.create(request);
        ApiResponse<NguoiDungDto> response = ApiResponse.success(201, "Tạo người dùng thành công", created);
        return ResponseEntity.status(201).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<NguoiDungDto>> update(
            @PathVariable Long id,
            @Valid @RequestBody NguoiDungRequest request
    ) {
        NguoiDungDto updated = nguoiDungService.update(id, request);
        ApiResponse<NguoiDungDto> response = ApiResponse.success(200, "Cập nhật người dùng thành công", updated);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        nguoiDungService.delete(id);
        ApiResponse<Void> response = ApiResponse.success(200, "Xóa người dùng thành công", null);
        return ResponseEntity.ok(response);
    }
}
