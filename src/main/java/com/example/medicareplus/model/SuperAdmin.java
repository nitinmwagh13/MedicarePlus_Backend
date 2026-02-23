package com.example.medicareplus.model;

import java.time.LocalDateTime;

public class SuperAdmin {

    private Long superAdminId;
    private Long userId;
    private LocalDateTime createdAt;

    public SuperAdmin() {}

    public SuperAdmin(Long superAdminId, Long userId, LocalDateTime createdAt) {
        this.superAdminId = superAdminId;
        this.userId = userId;
        this.createdAt = createdAt;
    }

    public Long getSuperAdminId() {
        return superAdminId;
    }

    public void setSuperAdminId(Long superAdminId) {
        this.superAdminId = superAdminId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}