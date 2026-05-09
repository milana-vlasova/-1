package com.example.practos4.repository;

import com.example.practos4.model.InfoAppointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InfoAppointmentRepository extends JpaRepository<InfoAppointment, Long> {
    List<InfoAppointment> findByStatusIgnoreCase(String status);
}