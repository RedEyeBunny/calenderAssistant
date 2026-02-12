package com.harshit.calenderAssistant.services;

import com.harshit.calenderAssistant.dtos.*;

import java.util.List;

public interface MeetingService {

    void bookMeeting(CreateMeetingRequest request);

    List<Long> findConflicts(ConflictRequest request);

    List<FreeSlotResponse> findFreeSlots(FreeSlotRequest request);


}
