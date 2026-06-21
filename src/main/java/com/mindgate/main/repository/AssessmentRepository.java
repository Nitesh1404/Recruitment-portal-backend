package com.mindgate.main.repository;

import java.util.List;

import com.mindgate.main.domain.Assessment;
import com.mindgate.main.dto.AssessmentRequestDto;
import com.mindgate.main.dto.AssessmentResponseDto;

public interface AssessmentRepository {
	
	String addAssessment(AssessmentRequestDto assessmentRequestDto);

	AssessmentResponseDto getAssessmentWithDetails(String assessmentId);

	AssessmentResponseDto getAssessmentByInterviewId(String interviewId);
	
}
