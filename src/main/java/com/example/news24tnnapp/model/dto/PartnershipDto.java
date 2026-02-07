package com.example.news24tnnapp.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PartnershipDto {
       @NotBlank(message = "Ad və Soyad boş ola bilməz")
        private String fullName;

        @NotBlank(message = "Şirkət adı boş ola bilməz")
        private String companyName;

        @NotBlank(message = "Email boş ola bilməz")
        @Email(message = "Düzgün email formatı daxil edin")
        private String email;

        @NotBlank(message = "Əlaqə nömrəsi boş ola bilməz")
        private String phoneNumber;
    }

