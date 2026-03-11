package com.project.ktp.repository;

import com.project.ktp.entity.Ktp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface KtpRepository extends JpaRepository<Ktp, Integer> {

    /**
     * Check if a KTP with the given nomor KTP already exists
     */
    boolean existsByNomorKtp(String nomorKtp);

    /**
     * Find KTP by nomor KTP
     */
    Optional<Ktp> findByNomorKtp(String nomorKtp);
}
