package com.example.main.services;

import com.example.main.entities.ActivityLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ActivityLogService {

    void log(String action, String username, String description, String ipAddress);

    Page<ActivityLog> getLogs(String search, String action, Pageable pageable);

    byte[] exportLogs(String search, String action);

    List<ActivityLog> getAllLogsForExport(String search, String action);
}
