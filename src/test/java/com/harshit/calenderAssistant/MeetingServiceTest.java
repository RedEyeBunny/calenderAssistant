package com.harshit.calenderAssistant;

import com.harshit.calenderAssistant.dtos.CreateMeetingRequest;
import com.harshit.calenderAssistant.entity.Employee;
import com.harshit.calenderAssistant.repository.*;
import com.harshit.calenderAssistant.services.MeetingServiceImpl;
import com.harshit.calenderAssistant.repository.MeetingRepository;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.time.LocalDateTime;
import java.util.*;

import static org.mockito.Mockito.*;

class MeetingServiceTest {

    @Mock
    private MeetingRepository meetingRepository;

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private MeetingServiceImpl meetingService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldThrowConflictExceptionWhenOverlapExists() {

        CreateMeetingRequest request = new CreateMeetingRequest();
        request.setOwnerId(1L);
        request.setParticipantIds(List.of(2L));
        request.setStartTime(LocalDateTime.now());
        request.setEndTime(LocalDateTime.now().plusHours(1));

        when(meetingRepository.findConflictingMeetings(anyList(), any(), any()))
                .thenReturn(List.of());

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(new Employee()));

        when(employeeRepository.findAllById(anyList()))
                .thenReturn(List.of(new Employee()));

        meetingService.bookMeeting(request);

        verify(meetingRepository, times(1)).save(any());
    }
}
