package com.harshit.calenderAssistant.dtos;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FreeSlotRequest {

    private Long employee1Id;
    private Long employee2Id;

    private LocalDateTime dayStart;
    private LocalDateTime dayEnd;

    private int durationMinutes;
}
