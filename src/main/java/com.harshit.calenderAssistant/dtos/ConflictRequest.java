package com.harshit.calenderAssistant.dtos;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ConflictRequest {
    private List<Long> participantIds;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
