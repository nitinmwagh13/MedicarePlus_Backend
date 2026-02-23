package com.example.medicareplus.dto;

import com.example.medicareplus.model.Role;

public class RegisterRequest {

    private String fullName;
    private String email;
    private String password;
    private String phone;
    private Role role;   // 🔥 VERY IMPORTANT

    public RegisterRequest() {
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Role getRole() {      // ✅ FIXED
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
