package com.example.main.repository;

import com.example.main.entities.ActivityLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ActivityLogRepository
        extends JpaRepository<ActivityLog, Long> {


    @Query("""
        SELECT a
        FROM ActivityLog a
        WHERE
        (:search IS NULL OR
         LOWER(a.username) LIKE LOWER(CONCAT('%', :search, '%'))
         OR
         LOWER(a.action) LIKE LOWER(CONCAT('%', :search, '%')))
        AND
        (:action IS NULL OR :action = 'All' OR a.action = :action)
        ORDER BY a.createdDate DESC
        """)
    Page<ActivityLog> searchLogs(
            @Param("search") String search,
            @Param("action") String action,
            Pageable pageable
    );

    @Query("""
    SELECT a
    FROM ActivityLog a
    WHERE
        (:search IS NULL
         OR LOWER(a.username) LIKE LOWER(CONCAT('%', :search, '%'))
         OR LOWER(a.description) LIKE LOWER(CONCAT('%', :search, '%')))
    AND
        (:action IS NULL
         OR a.action = :action)
    ORDER BY a.createdDate DESC
    """)
    List<ActivityLog> searchLogsForExport(
            @Param("search") String search,
            @Param("action") String action
    );
}