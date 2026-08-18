package com.example.main.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "activity_logs")
public class ActivityLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer userId;

    private String username;

    @Column(nullable = false)
    private String action;

    private String description;
    private String entityType;
    private Integer entityId;
    private String ipAddress;


    @Column(nullable = false)
    private LocalDateTime createdDate;

    @PrePersist
    public void onCreate(){
        createdDate = LocalDateTime.now();
    }

}
