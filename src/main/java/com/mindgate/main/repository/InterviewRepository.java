package com.mindgate.main.repository;
import com.mindgate.main.dto.InterviewResponseDto;
import java.util.List;

import com.mindgate.main.domain.Interview;
import com.mindgate.main.dto.InterviewUpdateDto;

public interface InterviewRepository {
	
	boolean updateInterviewStatus(InterviewUpdateDto interviewUpdateDto);
	boolean addInterview(Interview interviewDetails);
	public String getInterviewIdByCandidateId(String candidateId);
	List<InterviewResponseDto> getScheduledInterview(String empId);
	List<InterviewResponseDto> getAllCompletedInterview(String empId);
	
}
