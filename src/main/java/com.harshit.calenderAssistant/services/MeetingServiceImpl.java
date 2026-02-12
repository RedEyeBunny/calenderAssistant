package com.harshit.calenderAssistant.services;

import com.harshit.calenderAssistant.dtos.*;
import com.harshit.calenderAssistant.entity.*;
import com.harshit.calenderAssistant.exceptions.ConflictException;
import com.harshit.calenderAssistant.repository.*;
import com.harshit.calenderAssistant.services.MeetingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class MeetingServiceImpl implements MeetingService {

    private final MeetingRepository meetingRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public void bookMeeting(CreateMeetingRequest request) {

        List<Long> employeeIds = new ArrayList<>();
        employeeIds.add(request.getOwnerId());
        employeeIds.addAll(request.getParticipantIds());

        var conflicts = meetingRepository.findConflictingMeetings(
                employeeIds,
                request.getStartTime(),
                request.getEndTime()
        );

        if (!conflicts.isEmpty()) {
            throw new ConflictException("Meeting conflict detected");
        }

        Employee owner = employeeRepository.findById(request.getOwnerId())
                .orElseThrow(() -> new RuntimeException("Owner not found"));

        List<Employee> participants =
                employeeRepository.findAllById(request.getParticipantIds());

        Meeting meeting = Meeting.builder()
                .owner(owner)
                .participants(participants)
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .build();

        meetingRepository.save(meeting);
    }

    @Override
    public List<FreeSlotResponse> findFreeSlots(FreeSlotRequest request) {

        List<Long> employeeIds = List.of(
                request.getEmployee1Id(),
                request.getEmployee2Id()
        );
        List<Meeting> meetings =
                meetingRepository.findMeetingsForEmployees(employeeIds);

        meetings.sort(Comparator.comparing(Meeting::getStartTime));
        List<FreeSlotResponse> freeSlots = new ArrayList<>();
        LocalDateTime current = request.getDayStart();

        for (Meeting meeting : meetings) {
            if (meeting.getStartTime().isAfter(current)) {
                long gapMinutes =
                        java.time.Duration.between(current, meeting.getStartTime()).toMinutes();
                if (gapMinutes >= request.getDurationMinutes()) {
                    freeSlots.add(
                            new FreeSlotResponse(current, meeting.getStartTime())
                    );
                }
            }
            if (meeting.getEndTime().isAfter(current)) {
                current = meeting.getEndTime();
            }
        }
        if (current.isBefore(request.getDayEnd())) {
            long gapMinutes =
                    java.time.Duration.between(current, request.getDayEnd()).toMinutes();
            if (gapMinutes >= request.getDurationMinutes()) {
                freeSlots.add(
                        new FreeSlotResponse(current, request.getDayEnd())
                );
            }
        }
        return freeSlots;
    }


    @Override
    public List<Long> findConflicts(ConflictRequest request) {

        var conflicts = meetingRepository.findConflictingMeetings(
                request.getParticipantIds(),
                request.getStartTime(),
                request.getEndTime()
        );

        Set<Long> conflictIds = new HashSet<>();

        for (Meeting m : conflicts) {
            conflictIds.add(m.getOwner().getId());
            m.getParticipants().forEach(p -> conflictIds.add(p.getId()));
        }

        return new ArrayList<>(conflictIds);
    }
}
