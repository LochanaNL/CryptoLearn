package com.cryptolearn.entity;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Data

@Entity   //tells JPA that the class represents database data.
@Table(name = "users")  //tells JPA which database table is associated with that class.
public class User {

    @Id     //represents primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) //As MySQL AUTOINCREMENT generates user id
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @JsonIgnore
    private String password;

    @Column(nullable = false)  
    private LocalDateTime createdAt;

    private LocalDateTime lastLoginAt;

    public Long getUserId() {
    return userId;
}

public void setUserId(Long userId) {
    this.userId = userId;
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

public LocalDateTime getCreatedAt() {
    return createdAt;
}

public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
}

public LocalDateTime getLastLoginAt() {
    return lastLoginAt;
}

public void setLastLoginAt(LocalDateTime lastLoginAt) {
    this.lastLoginAt = lastLoginAt;
}
}