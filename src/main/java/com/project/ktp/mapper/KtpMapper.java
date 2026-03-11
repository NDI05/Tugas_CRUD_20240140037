package com.project.ktp.mapper;

import com.project.ktp.dto.KtpRequest;
import com.project.ktp.dto.KtpResponse;
import com.project.ktp.entity.Ktp;
import org.springframework.stereotype.Component;

@Component
public class KtpMapper {

    /**
     * Convert KtpRequest DTO to Ktp Entity
     */
    public Ktp toEntity(KtpRequest request) {
        Ktp ktp = new Ktp();
        ktp.setNomorKtp(request.getNomorKtp());
        ktp.setNamaLengkap(request.getNamaLengkap());
        ktp.setAlamat(request.getAlamat());
        ktp.setTanggalLahir(request.getTanggalLahir());
        ktp.setJenisKelamin(request.getJenisKelamin());
        return ktp;
    }

    /**
     * Convert Ktp Entity to KtpResponse DTO
     */
    public KtpResponse toResponse(Ktp ktp) {
        KtpResponse response = new KtpResponse();
        response.setId(ktp.getId());
        response.setNomorKtp(ktp.getNomorKtp());
        response.setNamaLengkap(ktp.getNamaLengkap());
        response.setAlamat(ktp.getAlamat());
        response.setTanggalLahir(ktp.getTanggalLahir());
        response.setJenisKelamin(ktp.getJenisKelamin());
        return response;
    }

    /**
     * Update existing Ktp Entity from KtpRequest DTO
     */
    public void updateEntity(Ktp ktp, KtpRequest request) {
        ktp.setNomorKtp(request.getNomorKtp());
        ktp.setNamaLengkap(request.getNamaLengkap());
        ktp.setAlamat(request.getAlamat());
        ktp.setTanggalLahir(request.getTanggalLahir());
        ktp.setJenisKelamin(request.getJenisKelamin());
    }
}
