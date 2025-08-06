// src/main/java/com/example/banglaquiz/entities/Player.java
package com.example.banglaquiz.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "players")
public class Player {
    @Id
    @Column(name = "student_id", length = 20)
    private String studentId;

    @Column(name = "registration_date")
    private LocalDateTime registrationDate = LocalDateTime.now();

    // Constructors
    public Player() {}

    public Player(String studentId) {
        this.studentId = studentId;
    }

    // Getters/Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public LocalDateTime getRegistrationDate() { return registrationDate; }
}