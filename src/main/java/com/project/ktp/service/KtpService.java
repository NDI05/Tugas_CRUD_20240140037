package com.project.ktp.service;

import com.project.ktp.dto.KtpRequest;
import com.project.ktp.dto.KtpResponse;

import java.util.List;

public interface KtpService {

    /**
     * Create a new KTP record
     */
    KtpResponse createKtp(KtpRequest request);

    /**
     * Get all KTP records
     */
    List<KtpResponse> getAllKtp();

    /**
     * Get KTP by ID
     */
    KtpResponse getKtpById(Integer id);

    /**
     * Update KTP by ID
     */
    KtpResponse updateKtp(Integer id, KtpRequest request);

    /**
     * Delete KTP by ID
     */
    void deleteKtp(Integer id);
}
