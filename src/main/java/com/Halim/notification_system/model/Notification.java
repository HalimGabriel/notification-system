package com.Halim.notification_system.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;


@Entity
@Table(name = "Notification")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Notification {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false)
        private String title;

        @Column(nullable = false)
        private String message;

        @Column(nullable = false)
        @CreationTimestamp
        private LocalDateTime createdAt;

        @Column(name = "is_read", nullable = false)
        private boolean read;

        @ManyToOne
        @JoinColumn(name = "user_id")
        private User user;

    }


