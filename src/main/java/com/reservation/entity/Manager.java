package com.reservation.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "manager")
public class Manager {

    @Id
    @Column(name = "id_manager", length = 4)
    private String idManager;

    @Column(nullable = false, length = 50)
    private String nama;

    @Column(length = 50)
    private String email;

    @Column(length = 15)
    private String telepon;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // ===== getter setter =====
    public String getIdManager() {
        return idManager;
    }

    public void setIdManager(String idManager) {
        this.idManager = idManager;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
