package com.example.practos4.repository;

import com.example.practos4.model.SalonService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SalonServiceRepository extends JpaRepository<SalonService, Long> {
    List<SalonService> findByServiceNameContainingIgnoreCase(String serviceName);
}