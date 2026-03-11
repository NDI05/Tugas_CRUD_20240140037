package com.project.ktp.util;

import org.springframework.stereotype.Component;

@Component
public class KtpValidator {

    /**
     * Validate that nomor KTP contains exactly 16 digits
     */
    public void validateNomorKtp(String nomorKtp) {
        if (nomorKtp == null || nomorKtp.isBlank()) {
            throw new IllegalArgumentException("Nomor KTP tidak boleh kosong");
        }
        if (!nomorKtp.matches("\\d{16}")) {
            throw new IllegalArgumentException("Nomor KTP harus terdiri dari 16 digit angka");
        }
    }

    /**
     * Validate jenis kelamin value
     */
    public void validateJenisKelamin(String jenisKelamin) {
        if (jenisKelamin == null || jenisKelamin.isBlank()) {
            throw new IllegalArgumentException("Jenis kelamin tidak boleh kosong");
        }
        if (!jenisKelamin.equalsIgnoreCase("Laki-laki") && !jenisKelamin.equalsIgnoreCase("Perempuan")) {
            throw new IllegalArgumentException("Jenis kelamin harus 'Laki-laki' atau 'Perempuan'");
        }
    }
}
