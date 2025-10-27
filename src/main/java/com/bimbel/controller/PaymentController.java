package com.bimbel.controller;

import com.bimbel.dto.ApiResponse;
import com.bimbel.dto.PaymentDTO;
import com.bimbel.service.PaymentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.Parameter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@CrossOrigin(origins = "*", maxAge = 3600)
@Tag(name = "Payment Management", description = "API untuk manajemen pembayaran penjualan")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    @Operation(summary = "Buat pembayaran baru", description = "Membuat record pembayaran untuk penjualan yang sudah dibuat")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Pembayaran berhasil dibuat"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Data tidak valid")
    })
    public ResponseEntity<ApiResponse<PaymentDTO>> createPayment(
            @Parameter(description = "ID penjualan") @RequestParam Long saleId,
            @Parameter(description = "Metode pembayaran (TRANSFER_BANK, CASH, E_WALLET, dll)") @RequestParam String paymentMethod,
            @Parameter(description = "Catatan pembayaran (opsional)") @RequestParam(required = false) String notes) {
        try {
            PaymentDTO payment = paymentService.createPayment(saleId, paymentMethod, notes);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "Pembayaran berhasil dibuat", payment, 201));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 400));
        }
    }

    @GetMapping("/sale/{saleId}")
    @Operation(summary = "Dapatkan pembayaran berdasarkan ID penjualan", description = "Mengambil detail pembayaran untuk penjualan tertentu")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Pembayaran berhasil diambil"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Pembayaran tidak ditemukan")
    })
    public ResponseEntity<ApiResponse<PaymentDTO>> getPaymentBySaleId(
            @Parameter(description = "ID penjualan") @PathVariable Long saleId) {
        try {
            PaymentDTO payment = paymentService.getPaymentBySaleId(saleId);
            return ResponseEntity.ok(new ApiResponse<>(true, "Pembayaran berhasil diambil", payment, 200));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 404));
        }
    }

    @GetMapping
    @Operation(summary = "Dapatkan semua pembayaran", description = "Mengambil daftar semua pembayaran (untuk monitoring admin)")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Pembayaran berhasil diambil"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Terjadi kesalahan server")
    })
    public ResponseEntity<ApiResponse<List<PaymentDTO>>> getAllPayments() {
        try {
            List<PaymentDTO> payments = paymentService.getAllPayments();
            return ResponseEntity.ok(new ApiResponse<>(true, "Pembayaran berhasil diambil", payments, 200));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 500));
        }
    }

    @PutMapping("/{paymentId}/status")
    @Operation(summary = "Perbarui status pembayaran", description = "Mengubah status pembayaran (PENDING, COMPLETED, FAILED)")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Status pembayaran berhasil diperbarui"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Data tidak valid")
    })
    public ResponseEntity<ApiResponse<PaymentDTO>> updatePaymentStatus(
            @Parameter(description = "ID pembayaran") @PathVariable Long paymentId,
            @Parameter(description = "Status baru") @RequestParam String status) {
        try {
            PaymentDTO payment = paymentService.updatePaymentStatus(paymentId, status);
            return ResponseEntity.ok(new ApiResponse<>(true, "Status pembayaran berhasil diperbarui", payment, 200));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 400));
        }
    }
}
