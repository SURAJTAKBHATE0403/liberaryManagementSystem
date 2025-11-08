package com.studentmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String setNumber;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String phoneNumber;

    @Column(nullable = false)
    private LocalDate admissionDate;

    @Column(nullable = false)
    private LocalDate admissionExpiryDate;

    // ✅ New Field to track notification status
    @Column(nullable = false)
    private boolean notificationSent = false;

    // ✅ Fix: Add manual setter for ID if needed explicitly
    public void setId(Long id) {
        this.id = id;
    }
}
