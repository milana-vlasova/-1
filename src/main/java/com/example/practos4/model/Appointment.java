package com.example.practos4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "appointments")
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_appointment")
    private Long id;

    @NotNull(message = "Клиент обязателен")
    @Column(name = "client_id", nullable = false)
    private Long clientId;

    @NotNull(message = "Сотрудник обязателен")
    @Column(name = "employee_id", nullable = false)
    private Long employeeId;

    @NotNull(message = "Услуга обязательна")
    @Column(name = "services_id", nullable = false)
    private Long servicesId;

    @NotNull(message = "Информация о записи обязательна")
    @Column(name = "information_about_appointment_id", nullable = false)
    private Long informationAboutAppointmentId;

    public Appointment() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }
    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
    public Long getServicesId() { return servicesId; }
    public void setServicesId(Long servicesId) { this.servicesId = servicesId; }
    public Long getInformationAboutAppointmentId() { return informationAboutAppointmentId; }
    public void setInformationAboutAppointmentId(Long informationAboutAppointmentId) {
        this.informationAboutAppointmentId = informationAboutAppointmentId;
    }
}