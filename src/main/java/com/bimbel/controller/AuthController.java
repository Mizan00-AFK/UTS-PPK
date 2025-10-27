package com.bimbel.controller;

import com.bimbel.dto.*;
import com.bimbel.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
@Tag(name = "Authentication", description = "API untuk autentikasi pengguna (login dan registrasi)")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    @Operation(summary = "Registrasi pengguna baru", description = "Membuat akun pengguna baru dengan username, email, dan password")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Registrasi berhasil"),
            @ApiResponse(responseCode = "400", description = "Data tidak valid atau username/email sudah terdaftar")
    })
    public ResponseEntity<com.bimbel.dto.ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest request) {
        try {
            AuthResponse response = userService.register(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new com.bimbel.dto.ApiResponse<>(true, "Registrasi berhasil", response, 201));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new com.bimbel.dto.ApiResponse<>(false, e.getMessage(), null, 400));
        }
    }

    @PostMapping("/login")
    @Operation(summary = "Login pengguna", description = "Melakukan login dengan username dan password untuk mendapatkan JWT token")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login berhasil"),
            @ApiResponse(responseCode = "401", description = "Username atau password salah")
    })
    public ResponseEntity<com.bimbel.dto.ApiResponse<AuthResponse>> login(@Valid @RequestBody AuthRequest request) {
        try {
            AuthResponse response = userService.login(request);
            return ResponseEntity.ok(new com.bimbel.dto.ApiResponse<>(true, "Login berhasil", response, 200));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new com.bimbel.dto.ApiResponse<>(false, e.getMessage(), null, 401));
        }
    }
}
