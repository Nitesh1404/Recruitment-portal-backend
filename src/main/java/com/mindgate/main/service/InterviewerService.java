package com.mindgate.main.service;

import java.util.List;

import com.mindgate.main.domain.Interview;
import com.mindgate.main.dto.AssessmentRequestDto;
import com.mindgate.main.dto.AssessmentResponseDto;
import com.mindgate.main.dto.InterviewResponseDto;

public interface InterviewerService {

	AssessmentResponseDto addNewAssessment(AssessmentRequestDto assessmentRequestDto);

	AssessmentResponseDto getAssessmentByInterviewId(String interviewId);


	boolean updateAvailability(String empId, boolean flag);

	List<InterviewResponseDto> getAllCompletedInterviews(String interviewerId);

	List<InterviewResponseDto> getAllScheduledInterviews(String interviewerId);
	

}
