package com.sandeep.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String name;
    private String email;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String oauthProvider;
    private String location;

    @Column(name = "is_available")
    private boolean available;

    public User() {
    }

    public User(Long userId, String name, String email, Role role, String oauthProvider, String location, boolean available) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.role = role;
        this.oauthProvider = oauthProvider;
        this.location = location;
        this.available = available;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getOauthProvider() {
        return oauthProvider;
    }

    public void setOauthProvider(String oauthProvider) {
        this.oauthProvider = oauthProvider;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}

enum Role {
    CUSTOMER, WORKER, ADMIN
}
