package com.project.ktp.impl;

import com.project.ktp.dto.KtpRequest;
import com.project.ktp.dto.KtpResponse;
import com.project.ktp.entity.Ktp;
import com.project.ktp.exception.DuplicateResourceException;
import com.project.ktp.exception.ResourceNotFoundException;
import com.project.ktp.mapper.KtpMapper;
import com.project.ktp.repository.KtpRepository;
import com.project.ktp.service.KtpService;
import com.project.ktp.util.KtpValidator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class KtpServiceImpl implements KtpService {

    private final KtpRepository ktpRepository;
    private final KtpMapper ktpMapper;
    private final KtpValidator ktpValidator;

    public KtpServiceImpl(KtpRepository ktpRepository, KtpMapper ktpMapper, KtpValidator ktpValidator) {
        this.ktpRepository = ktpRepository;
        this.ktpMapper = ktpMapper;
        this.ktpValidator = ktpValidator;
    }

    @Override
    public KtpResponse createKtp(KtpRequest request) {
        // Validate nomor KTP format
        ktpValidator.validateNomorKtp(request.getNomorKtp());

        // Check for duplicate nomor KTP
        if (ktpRepository.existsByNomorKtp(request.getNomorKtp())) {
            throw new DuplicateResourceException("Nomor KTP '" + request.getNomorKtp() + "' sudah terdaftar");
        }

        // Validate jenis kelamin
        ktpValidator.validateJenisKelamin(request.getJenisKelamin());

        Ktp ktp = ktpMapper.toEntity(request);
        Ktp savedKtp = ktpRepository.save(ktp);
        return ktpMapper.toResponse(savedKtp);
    }

    @Override
    @Transactional(readOnly = true)
    public List<KtpResponse> getAllKtp() {
        return ktpRepository.findAll()
                .stream()
                .map(ktpMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public KtpResponse getKtpById(Integer id) {
        Ktp ktp = ktpRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Data KTP dengan ID " + id + " tidak ditemukan"));
        return ktpMapper.toResponse(ktp);
    }

    @Override
    public KtpResponse updateKtp(Integer id, KtpRequest request) {
        Ktp existingKtp = ktpRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Data KTP dengan ID " + id + " tidak ditemukan"));

        // Validate nomor KTP format
        ktpValidator.validateNomorKtp(request.getNomorKtp());

        // Check for duplicate nomor KTP (only if nomor KTP is changed)
        if (!existingKtp.getNomorKtp().equals(request.getNomorKtp())
                && ktpRepository.existsByNomorKtp(request.getNomorKtp())) {
            throw new DuplicateResourceException("Nomor KTP '" + request.getNomorKtp() + "' sudah terdaftar");
        }

        // Validate jenis kelamin
        ktpValidator.validateJenisKelamin(request.getJenisKelamin());

        ktpMapper.updateEntity(existingKtp, request);
        Ktp updatedKtp = ktpRepository.save(existingKtp);
        return ktpMapper.toResponse(updatedKtp);
    }

    @Override
    public void deleteKtp(Integer id) {
        if (!ktpRepository.existsById(id)) {
            throw new ResourceNotFoundException("Data KTP dengan ID " + id + " tidak ditemukan");
        }
        ktpRepository.deleteById(id);
    }
}
