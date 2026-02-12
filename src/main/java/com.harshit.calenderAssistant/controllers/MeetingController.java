package com.harshit.calenderAssistant.controllers;

import com.harshit.calenderAssistant.dtos.ConflictRequest;
import com.harshit.calenderAssistant.dtos.CreateMeetingRequest;
import com.harshit.calenderAssistant.dtos.FreeSlotRequest;
import com.harshit.calenderAssistant.dtos.FreeSlotResponse;
import com.harshit.calenderAssistant.services.MeetingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/meetings")

public class MeetingController {

    private final MeetingService meetingService;

    public MeetingController(MeetingService meetingService) {
        this.meetingService = meetingService;
    }

    @PostMapping
    public String createMeeting(@Valid @RequestBody CreateMeetingRequest request) {
        meetingService.bookMeeting(request);
        return "Meeting booked successfully";
    }

    @PostMapping("/conflicts")
    public List<Long> checkConflicts(@RequestBody ConflictRequest request) {
        return meetingService.findConflicts(request);
    }

    @PostMapping("/free-slots")
    public List<FreeSlotResponse> getFreeSlots(
            @RequestBody FreeSlotRequest request) {
        return meetingService.findFreeSlots(request);
    }

}
