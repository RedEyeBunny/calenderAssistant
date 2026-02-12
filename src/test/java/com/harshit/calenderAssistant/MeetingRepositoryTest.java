package com.harshit.calenderAssistant;

import com.harshit.calenderAssistant.entity.*;
import com.harshit.calenderAssistant.repository.EmployeeRepository;
import com.harshit.calenderAssistant.repository.MeetingRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class MeetingRepositoryTest {

    @Autowired
    private MeetingRepository meetingRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    void shouldDetectConflictingMeeting() {

        Employee emp = employeeRepository.save(
                Employee.builder().name("John").build()
        );

        Meeting meeting = Meeting.builder()
                .owner(emp)
                .startTime(LocalDateTime.now())
                .endTime(LocalDateTime.now().plusHours(1))
                .build();

        meetingRepository.save(meeting);

        var conflicts = meetingRepository.findConflictingMeetings(
                List.of(emp.getId()),
                LocalDateTime.now().plusMinutes(30),
                LocalDateTime.now().plusHours(2)
        );

        assertThat(conflicts).isNotEmpty();
    }
}
