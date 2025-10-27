package com.bimbel.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "Username tidak boleh kosong")
    private String username; // ✅ Tambahkan ini

    @Email(message = "Email harus valid")
    @NotBlank(message = "Email tidak boleh kosong")
    private String email;

    @NotBlank(message = "Password tidak boleh kosong")
    @Size(min = 6, message = "Password minimal 6 karakter")
    private String password;

    @NotBlank(message = "Nama lengkap tidak boleh kosong")
    private String fullName;

    @NotBlank(message = "Nomor telepon tidak boleh kosong")
    private String phoneNumber;

    private String address;
}
