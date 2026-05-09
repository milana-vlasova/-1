package com.example.practos4.service;

import com.example.practos4.model.Certificate;
import com.example.practos4.repository.CertificateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CertificateService {
    @Autowired
    private CertificateRepository certificateRepository;

    public List<Certificate> findAll() {
        return certificateRepository.findAll();
    }

    public List<Certificate> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Certificate> certificatePage = certificateRepository.findAll(pageable);
        return certificatePage.getContent();
    }

    public int getTotalPages(int size) {
        return (int) Math.ceil((double) certificateRepository.count() / size);
    }

    public Optional<Certificate> findById(Long id) {
        return certificateRepository.findById(id);
    }

    public List<Certificate> findByClientId(Long clientId) {
        return certificateRepository.findByClientId(clientId);
    }

    public Certificate save(Certificate certificate) {
        if (certificate.getAvailability() == null) {
            certificate.setAvailability(true);
        }
        return certificateRepository.save(certificate);
    }

    public void deleteById(Long id) {
        certificateRepository.deleteById(id);
    }
}