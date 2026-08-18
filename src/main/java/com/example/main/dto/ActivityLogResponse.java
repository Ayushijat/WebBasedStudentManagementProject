package com.example.main.dto;

import java.time.LocalDateTime;

public class ActivityLogResponse {

    private Long id;
    private String action;
    private String username;
    private String description;
    private String ipAddress;
    private LocalDateTime createdDate;

    private ActivityLogResponse(
            Long id,
            String action,
            String username,
            String description,
            String ipAddress,
            LocalDateTime createdDate
    ){
        this.id = id;
        this.action = action;
        this.username = username;
        this.description = description;
        this.ipAddress = ipAddress;
        this.createdDate = createdDate;
    }

    public Long getId() {
        return id;
    }

    public String getAction() {
        return action;
    }

    public String getUsername() {
        return username;
    }

    public String getDescription() {
        return description;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

}
