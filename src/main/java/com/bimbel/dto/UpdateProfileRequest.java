package com.bimbel.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProfileRequest {
    @NotBlank(message = "Nama lengkap tidak boleh kosong")
    private String fullName;

    @NotBlank(message = "Nomor telepon tidak boleh kosong")
    private String phoneNumber;

    private String address;
}
