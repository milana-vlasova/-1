package com.example.practos4.repository;

import com.example.practos4.model.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CertificateRepository extends JpaRepository<Certificate, Long> {
    List<Certificate> findByClientId(Long clientId);
    List<Certificate> findByAvailability(Boolean availability);
}