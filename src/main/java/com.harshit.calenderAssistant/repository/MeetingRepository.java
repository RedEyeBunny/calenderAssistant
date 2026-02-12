package com.harshit.calenderAssistant.repository;

import com.harshit.calenderAssistant.entity.Meeting;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface MeetingRepository extends JpaRepository<Meeting, Long> {

    @Query("""
        SELECT DISTINCT m FROM Meeting m
        LEFT JOIN m.participants p
        WHERE (m.owner.id IN :employeeIds OR p.id IN :employeeIds)
        AND m.startTime < :endTime
        AND m.endTime > :startTime
    """)
    List<Meeting> findConflictingMeetings(
            @Param("employeeIds") List<Long> employeeIds,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime
    );

    @Query("""
        SELECT DISTINCT m FROM Meeting m
        LEFT JOIN m.participants p
        WHERE m.owner.id IN :employeeIds OR p.id IN :employeeIds
        ORDER BY m.startTime
    """)
    List<Meeting> findMeetingsForEmployees(@Param("employeeIds") List<Long> employeeIds);
}
