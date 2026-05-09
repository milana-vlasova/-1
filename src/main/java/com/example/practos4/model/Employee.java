package com.example.practos4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_employee")
    private Long id;

    @NotBlank(message = "Должность не может быть пустой")
    @Size(min = 2, max = 50, message = "Должность должна быть от 2 до 50 символов")
    @Column(name = "position", nullable = false, length = 50)
    private String position;

    @NotNull(message = "Дата найма обязательна")
    @PastOrPresent(message = "Дата найма не может быть в будущем")
    @Column(name = "hire_date", nullable = false)
    private LocalDate hireDate;

    @NotNull(message = "Зарплата обязательна")
    @Positive(message = "Зарплата должна быть положительной")
    @DecimalMin(value = "0.01", message = "Зарплата должна быть не менее 0.01")
    @Column(name = "salary", nullable = false, precision = 10, scale = 2)
    private BigDecimal salary;

    @NotNull(message = "Пользователь обязателен")
    @Column(name = "users_id", nullable = false)
    private Long userId;

    public Employee() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
    public BigDecimal getSalary() { return salary; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}