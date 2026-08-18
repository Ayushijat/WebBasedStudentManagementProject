package com.example.main.controllers;

import com.example.main.entities.ActivityLog;
import com.example.main.services.ActivityLogService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/activity_logs")
@CrossOrigin(origins = "http://localhost:5173")
public class ActivityLogController {

    @Autowired
    private ActivityLogService service;

    @GetMapping

    public ResponseEntity<Page<ActivityLog>> getLogs(

            @RequestParam(required = false) String search,
            @RequestParam(required = false) String action,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        PageRequest pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.DESC,"createdDate")
            );

        return ResponseEntity.ok(
                service.getLogs(
                        search,
                        action,
                        pageable
                )
        );

    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> exportLogs(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String action
    ){


        byte[] csv = service.exportLogs(
                search,
                action
        );

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename:activity_logs.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(csv);
    }




}
