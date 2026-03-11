package com.project.ktp.controller;

import com.project.ktp.dto.KtpRequest;
import com.project.ktp.dto.KtpResponse;
import com.project.ktp.model.ApiResponse;
import com.project.ktp.service.KtpService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ktp")
@CrossOrigin(origins = "*")
public class KtpController {

    private final KtpService ktpService;

    public KtpController(KtpService ktpService) {
        this.ktpService = ktpService;
    }

    /**
     * POST /ktp - Menambah data KTP baru
     */
    @PostMapping
    public ResponseEntity<ApiResponse<KtpResponse>> createKtp(@Valid @RequestBody KtpRequest request) {
        KtpResponse response = ktpService.createKtp(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Data KTP berhasil ditambahkan", response));
    }

    /**
     * GET /ktp - Mengambil seluruh data KTP
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<KtpResponse>>> getAllKtp() {
        List<KtpResponse> responses = ktpService.getAllKtp();
        return ResponseEntity
                .ok(ApiResponse.success("Data KTP berhasil diambil", responses));
    }

    /**
     * GET /ktp/{id} - Mengambil data KTP berdasarkan ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<KtpResponse>> getKtpById(@PathVariable Integer id) {
        KtpResponse response = ktpService.getKtpById(id);
        return ResponseEntity
                .ok(ApiResponse.success("Data KTP berhasil diambil", response));
    }

    /**
     * PUT /ktp/{id} - Memperbarui data KTP berdasarkan ID
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<KtpResponse>> updateKtp(@PathVariable Integer id,
                                                               @Valid @RequestBody KtpRequest request) {
        KtpResponse response = ktpService.updateKtp(id, request);
        return ResponseEntity
                .ok(ApiResponse.success("Data KTP berhasil diperbarui", response));
    }

    /**
     * DELETE /ktp/{id} - Menghapus data KTP berdasarkan ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteKtp(@PathVariable Integer id) {
        ktpService.deleteKtp(id);
        return ResponseEntity
                .ok(ApiResponse.success("Data KTP berhasil dihapus"));
    }
}
