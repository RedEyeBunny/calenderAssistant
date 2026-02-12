package com.harshit.calenderAssistant.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class FreeSlotResponse {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
