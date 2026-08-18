package com.example.main.services;

import com.example.main.entities.ActivityLog;
import com.example.main.repository.ActivityLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class ActivityLogServiceImpl implements ActivityLogService{

    @Autowired
    private ActivityLogRepository repository;



    @Override
    public void log(String action, String username, String description, String ipAddress) {
        ActivityLog log = new ActivityLog();

        log.setAction(action);
        log.setUsername(username);
        log.setDescription(description);
        log.setIpAddress(ipAddress);

        repository.save(log);
    }

    @Override
    public Page<ActivityLog> getLogs(String search, String action, Pageable pageable) {
        if(search != null && search.trim().isEmpty()){
            search = null;
        }

        if(action != null && action.trim().isEmpty()){
            action = null;
        }

        return repository.searchLogs(search, action, pageable);
    }

    @Override
    public byte[] exportLogs(String search, String action) {
        if(search != null && search.trim().isEmpty()){
            search = null;
        }
        if(action != null && action.trim().isEmpty()){
            action = null;
        }

        Page<ActivityLog> page = repository.searchLogs(
                search,
                action,
                Pageable.unpaged()
        );

        List<ActivityLog> logs = page.getContent();

        StringBuilder csv = new StringBuilder();
        csv.append("ID,Username,Action,Description,IP Address,Created Date\n");

        for(ActivityLog log : logs){

            csv.append(log.getId()).append(",");
            csv.append(escapeCsv(log.getUsername())).append(",");
            csv.append(escapeCsv(log.getAction())).append(",");
            csv.append(escapeCsv(log.getDescription())).append(",");
            csv.append(escapeCsv(log.getIpAddress())).append(",");
            csv.append(log.getCreatedDate() != null ?log.getCreatedDate():"");
            csv.append("\n");
        }

        return csv.toString().getBytes(StandardCharsets.UTF_8);

    }

    @Override
    public List<ActivityLog> getAllLogsForExport(String search, String action) {
        if (search != null && search.trim().isEmpty()) {
            search = null;
        }

        if (action != null && action.trim().isEmpty()) {
            action = null;
        }

        return repository.searchLogsForExport(
                search,
                action
        );
    }


    private String escapeCsv(String value){
        if(value == null){
            return "";
        }
        if (
                value.contains(",") ||
                value.contains("\"") ||
                value.contains("\n")
        ) {

            return "\"" +
                    value.replace("\"", "\"\"") +
                    "\"";
        }

        return value;
    }


}
