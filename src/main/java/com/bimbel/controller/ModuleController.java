package com.bimbel.controller;

import com.bimbel.dto.ApiResponse;
import com.bimbel.dto.ModuleDTO;
import com.bimbel.service.ModuleService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.Parameter;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/modules")
@CrossOrigin(origins = "*", maxAge = 3600)
@Tag(name = "Module Management", description = "API untuk manajemen modul UTS dan UAS")
public class ModuleController {

    @Autowired
    private ModuleService moduleService;

    // ✅ GET ALL MODULES
    @GetMapping
    @Operation(summary = "Dapatkan semua modul", description = "Mengambil daftar lengkap semua modul yang tersedia")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Modul berhasil diambil"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Terjadi kesalahan server")
    })
    public ResponseEntity<ApiResponse<List<ModuleDTO>>> getAllModules() {
        try {
            List<ModuleDTO> modules = moduleService.getAllModules();
            return ResponseEntity.ok(new ApiResponse<>(true, "Modul berhasil diambil", modules, 200));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 500));
        }
    }

    // ✅ GET MODULE BY ID
    @GetMapping("/{id}")
    @Operation(summary = "Dapatkan modul berdasarkan ID", description = "Mengambil detail modul spesifik berdasarkan ID")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Modul berhasil diambil"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Modul tidak ditemukan")
    })
    public ResponseEntity<ApiResponse<ModuleDTO>> getModuleById(
            @Parameter(description = "ID modul") @PathVariable Long id) {
        try {
            ModuleDTO module = moduleService.getModuleById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Modul berhasil diambil", module, 200));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 404));
        }
    }

    // ✅ GET MODULES BY TYPE (UTS / UAS)
    @GetMapping("/type/{type}")
    @Operation(summary = "Dapatkan modul berdasarkan tipe", description = "Mengambil daftar modul berdasarkan tipe (UTS atau UAS)")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Modul berhasil diambil"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Terjadi kesalahan server")
    })
    public ResponseEntity<ApiResponse<List<ModuleDTO>>> getModulesByType(
            @Parameter(description = "Tipe modul (UTS/UAS)") @PathVariable String type) {
        try {
            List<ModuleDTO> modules = moduleService.getModulesByType(type);
            return ResponseEntity.ok(new ApiResponse<>(true, "Modul berhasil diambil", modules, 200));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 500));
        }
    }

    // ✅ GET MODULES BY SUBJECT
    @GetMapping("/subject/{subject}")
    @Operation(summary = "Dapatkan modul berdasarkan mata pelajaran", description = "Mengambil daftar modul berdasarkan mata pelajaran")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Modul berhasil diambil"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Terjadi kesalahan server")
    })
    public ResponseEntity<ApiResponse<List<ModuleDTO>>> getModulesBySubject(
            @Parameter(description = "Nama mata pelajaran") @PathVariable String subject) {
        try {
            List<ModuleDTO> modules = moduleService.getModulesBySubject(subject);
            return ResponseEntity.ok(new ApiResponse<>(true, "Modul berhasil diambil", modules, 200));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 500));
        }
    }

    // ✅ CREATE MODULE
    @PostMapping
    @Operation(summary = "Buat modul baru", description = "Membuat modul baru dengan informasi lengkap")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Modul berhasil dibuat"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Data tidak valid")
    })
    public ResponseEntity<ApiResponse<ModuleDTO>> createModule(@Valid @RequestBody ModuleDTO moduleDTO) {
        try {
            ModuleDTO module = moduleService.createModule(moduleDTO);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(true, "Modul berhasil dibuat", module, 201));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 400));
        }
    }

    // ✅ UPDATE MODULE
    @PutMapping("/{id}")
    @Operation(summary = "Perbarui modul", description = "Mengubah informasi modul yang sudah ada")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Modul berhasil diperbarui"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Data tidak valid")
    })
    public ResponseEntity<ApiResponse<ModuleDTO>> updateModule(
            @Parameter(description = "ID modul") @PathVariable Long id,
            @Valid @RequestBody ModuleDTO moduleDTO) {
        try {
            ModuleDTO module = moduleService.updateModule(id, moduleDTO);
            return ResponseEntity.ok(new ApiResponse<>(true, "Modul berhasil diperbarui", module, 200));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 400));
        }
    }

    // ✅ DELETE MODULE
    @DeleteMapping("/{id}")
    @Operation(summary = "Hapus modul", description = "Menghapus modul dari sistem")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Modul berhasil dihapus"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Modul tidak ditemukan")
    })
    public ResponseEntity<ApiResponse<String>> deleteModule(
            @Parameter(description = "ID modul") @PathVariable Long id) {
        try {
            moduleService.deleteModule(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Modul berhasil dihapus", "Module deleted", 200));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null, 404));
        }
    }
}
