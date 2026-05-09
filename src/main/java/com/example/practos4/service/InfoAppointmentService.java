package com.example.practos4.service;

import com.example.practos4.model.InfoAppointment;
import com.example.practos4.repository.InfoAppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class InfoAppointmentService {
    @Autowired
    private InfoAppointmentRepository infoAppointmentRepository;

    public List<InfoAppointment> findAll() {
        return infoAppointmentRepository.findAll();
    }

    public List<InfoAppointment> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<InfoAppointment> infoPage = infoAppointmentRepository.findAll(pageable);
        return infoPage.getContent();
    }

    public int getTotalPages(int size) {
        return (int) Math.ceil((double) infoAppointmentRepository.count() / size);
    }

    public Optional<InfoAppointment> findById(Long id) {
        return infoAppointmentRepository.findById(id);
    }

    public List<InfoAppointment> findByStatus(String status) {
        return infoAppointmentRepository.findByStatusIgnoreCase(status);
    }

    public InfoAppointment save(InfoAppointment infoAppointment) {
        if (infoAppointment.getStatus() == null || infoAppointment.getStatus().isEmpty()) {
            infoAppointment.setStatus("Ожидает");
        }
        if (infoAppointment.getTotalPrice() == null) {
            infoAppointment.setTotalPrice(BigDecimal.ZERO);
        }
        return infoAppointmentRepository.save(infoAppointment);
    }

    public void deleteById(Long id) {
        infoAppointmentRepository.deleteById(id);
    }
}