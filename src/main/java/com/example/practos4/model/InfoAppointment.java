package com.example.practos4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "information_about_appointment")
public class InfoAppointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_information")
    private Long id;

    @NotBlank(message = "Дата и время записи обязательны")
    @Column(name = "appointment_date", nullable = false, length = 50)
    private String appointmentDate;

    @NotBlank(message = "Статус обязателен")
    @Pattern(regexp = "^(Подтверждена|Выполнена|Отменена|Ожидает)$",
            message = "Статус должен быть: Подтверждена, Выполнена, Отменена или Ожидает")
    @Column(name = "status", nullable = false, length = 20)
    private String status = "Ожидает";

    @NotNull(message = "Итоговая цена обязательна")
    @PositiveOrZero(message = "Итоговая цена не может быть отрицательной")
    @DecimalMin(value = "0.00", message = "Итоговая цена не может быть отрицательной")
    @Column(name = "total_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice = BigDecimal.ZERO;

    public InfoAppointment() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(String appointmentDate) { this.appointmentDate = appointmentDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
}