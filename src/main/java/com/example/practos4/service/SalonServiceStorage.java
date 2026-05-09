package com.example.practos4.service;

import com.example.practos4.model.SalonService;
import com.example.practos4.repository.SalonServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SalonServiceStorage {
    @Autowired
    private SalonServiceRepository salonServiceRepository;

    public List<SalonService> findAll() {
        return salonServiceRepository.findAll();
    }

    public List<SalonService> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<SalonService> servicePage = salonServiceRepository.findAll(pageable);
        return servicePage.getContent();
    }

    public int getTotalPages(int size) {
        return (int) Math.ceil((double) salonServiceRepository.count() / size);
    }

    public Optional<SalonService> findById(Long id) {
        return salonServiceRepository.findById(id);
    }

    public List<SalonService> findByServiceName(String serviceName) {
        return salonServiceRepository.findByServiceNameContainingIgnoreCase(serviceName);
    }

    public SalonService save(SalonService service) {
        return salonServiceRepository.save(service);
    }

    public void deleteById(Long id) {
        salonServiceRepository.deleteById(id);
    }
}