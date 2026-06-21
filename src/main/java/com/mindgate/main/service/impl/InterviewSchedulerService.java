package com.mindgate.main.service.impl;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.google.api.client.util.DateTime;
import com.google.api.services.calendar.Calendar;
import com.google.api.services.calendar.model.ConferenceData;
import com.google.api.services.calendar.model.ConferenceSolutionKey;
import com.google.api.services.calendar.model.CreateConferenceRequest;
import com.google.api.services.calendar.model.Event;
import com.google.api.services.calendar.model.EventAttendee;
import com.google.api.services.calendar.model.EventDateTime;
import com.mindgate.main.google.calenderservice.CalenderServiceUtil;

@Service
public class InterviewSchedulerService {
    
     public String scheduleInterview(String candidateEmail, ZonedDateTime startDate, ZonedDateTime endDate) throws Exception {
                  
            DateTimeFormatter formatter= DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

            String formattedStart=startDate.format(formatter);
            String formattedEnd= endDate.format(formatter);
            
            DateTime start= new DateTime(formattedStart);
            DateTime end= new DateTime(formattedEnd);

            Event event = new Event()
                    .setSummary("Interview with Candidate")
                    .setDescription("Technical round")
                    .setStart(new EventDateTime().setDateTime(start).setTimeZone("Asia/Kolkata"))
                    .setEnd(new EventDateTime().setDateTime(end).setTimeZone("Asia/Kolkata"))
                    .setAttendees(List.of(new EventAttendee().setEmail(candidateEmail)))
                    .setConferenceData(new ConferenceData()
                            .setCreateRequest(new CreateConferenceRequest()
                                    .setRequestId(UUID.randomUUID().toString())
                                    .setConferenceSolutionKey(new ConferenceSolutionKey().setType("hangoutsMeet"))));

            var calendarService = CalenderServiceUtil.getCalendarService();
            event = calendarService.events().insert("primary", event)
                    .setConferenceDataVersion(1)
                    .execute();

            return event.getHangoutLink();
        }
}