package com.bimbel.controller;

import com.bimbel.dto.ApiResponse;
import com.bimbel.dto.SaleDTO;
import com.bimbel.service.SaleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/sales")
@CrossOrigin(origins = "*", maxAge = 3600)
@Tag(name = "Sales Management", description = "API untuk manajemen penjualan modul")
public class SaleController {

    @Autowired
    private SaleService saleService;

    @PostMapping
    @Operation(summary = "Buat penjualan baru", description = "Membuat transaksi penjualan modul baru")
    @SecurityRequirement(name = "Bearer Authentication")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Penjualan berhasil dibuat"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Data tidak valid atau stok tidak cukup")
    })
    public ResponseEntity<ApiResponse<SaleDTO>> createSale(
            Authentication authentication,
            @Parameter(description = "ID modul yang dibeli") @RequestParam Long moduleId,
            @Parameter(description = "Jumlah modul yang dibeli") @RequestParam Integer quantity) {

        try {
            String email = authentication.getName();
            SaleDTO sale = saleService.createSale(email, moduleId, quantity);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "Penjualan berhasil dibuat", sale, 201));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 400));
        }
    }

    @GetMapping("/my-sales")
    @Operation(summary = "Dapatkan penjualan saya", description = "Mengambil daftar penjualan pengguna yang sedang login")
    @SecurityRequirement(name = "Bearer Authentication")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Penjualan berhasil diambil"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Terjadi kesalahan server")
    })
    public ResponseEntity<ApiResponse<List<SaleDTO>>> getUserSales(Authentication authentication) {
        try {
            String email = authentication.getName();
            List<SaleDTO> sales = saleService.getUserSales(email);
            return ResponseEntity.ok(new ApiResponse<>(true, "Penjualan berhasil diambil", sales, 200));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 500));
        }
    }

    @GetMapping
    @Operation(summary = "Dapatkan semua penjualan", description = "Mengambil daftar semua penjualan (untuk monitoring admin)")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Penjualan berhasil diambil"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Terjadi kesalahan server")
    })
    public ResponseEntity<ApiResponse<List<SaleDTO>>> getAllSales() {
        try {
            List<SaleDTO> sales = saleService.getAllSales();
            return ResponseEntity.ok(new ApiResponse<>(true, "Penjualan berhasil diambil", sales, 200));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 500));
        }
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Dapatkan penjualan berdasarkan status", description = "Mengambil daftar penjualan berdasarkan status (PENDING, COMPLETED, CANCELLED)")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Penjualan berhasil diambil"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Terjadi kesalahan server")
    })
    public ResponseEntity<ApiResponse<List<SaleDTO>>> getSalesByStatus(
            @Parameter(description = "Status penjualan") @PathVariable String status) {

        try {
            List<SaleDTO> sales = saleService.getSalesByStatus(status);
            return ResponseEntity.ok(new ApiResponse<>(true, "Penjualan berhasil diambil", sales, 200));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 500));
        }
    }

    @PutMapping("/{saleId}/status")
    @Operation(summary = "Perbarui status penjualan", description = "Mengubah status penjualan (untuk monitoring dan tracking)")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Status penjualan berhasil diperbarui"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Data tidak valid")
    })
    public ResponseEntity<ApiResponse<SaleDTO>> updateSaleStatus(
            @Parameter(description = "ID penjualan") @PathVariable Long saleId,
            @Parameter(description = "Status baru") @RequestParam String status) {

        try {
            SaleDTO sale = saleService.updateSaleStatus(saleId, status);
            return ResponseEntity.ok(new ApiResponse<>(true, "Status penjualan berhasil diperbarui", sale, 200));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 400));
        }
    }
}
