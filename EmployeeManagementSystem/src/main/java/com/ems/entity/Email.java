package com.ems.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "email")
@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor
public class Email {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String recipient;

    @Column(nullable = false)
    private String subject;

    @Column(nullable = false)
    private String message;

    private String status;
    private LocalDateTime sentAt;
}
