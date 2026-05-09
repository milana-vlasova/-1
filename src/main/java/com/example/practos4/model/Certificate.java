package com.example.practos4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "certificate")
public class Certificate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_certificate")
    private Long id;

    @NotNull(message = "Доступность должна быть указана")
    @Column(name = "nalichie", nullable = false)
    private Boolean availability = true;

    @Column(name = "client_id")
    private Long clientId;

    public Certificate() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Boolean getAvailability() { return availability; }
    public void setAvailability(Boolean availability) { this.availability = availability; }
    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }
}