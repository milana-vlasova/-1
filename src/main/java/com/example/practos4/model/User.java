package com.example.practos4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user")
    private Long id;

    @NotBlank(message = "Имя пользователя не может быть пустым")
    @Size(min = 3, max = 30, message = "Имя пользователя должно быть от 3 до 30 символов")
    @Column(name = "username", unique = true, nullable = false, length = 30)
    private String username;

    @NotBlank(message = "Пароль не может быть пустым")
    @Size(min = 4, max = 255, message = "Пароль должен быть от 4 до 255 символов")
    @Column(name = "password", nullable = false)
    private String password;

    @NotBlank(message = "Email не может быть пустым")
    @Email(message = "Введите корректный email")
    @Column(name = "email", unique = true, nullable = false, length = 50)
    private String email;

    @NotBlank(message = "Телефон не может быть пустым")
    @Pattern(regexp = "^\\+?[0-9\\s\\-()]{10,20}$", message = "Введите корректный номер телефона")
    @Column(name = "phone", nullable = false, length = 20)
    private String phone;

    @NotNull(message = "Дата регистрации обязательна")
    @Column(name = "registration_date", nullable = false)
    private LocalDate registrationDate;

    @NotNull(message = "Роль обязательна")
    @Column(name = "role_id", nullable = false)
    private Long roleId;

    public User() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public LocalDate getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }
    public Long getRoleId() { return roleId; }
    public void setRoleId(Long roleId) { this.roleId = roleId; }
}