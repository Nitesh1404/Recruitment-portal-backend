package com.mindgate.main.repository.mapper;

import com.mindgate.main.domain.Interview;
import com.mindgate.main.dto.InterviewerDto;

public class InterviewerMapper {
	public InterviewerMapper() {
		// TODO Auto-generated constructor stub
	}
	
	public static Interview mapToInterview(InterviewerDto interviewerDto , Interview interview) {
		interview.setCandidateId(interviewerDto.getCandidateId());
		interview.setInterviewerId(interviewerDto.getInterviewerId());
		interview.setInterviewId(interviewerDto.getInterviewId());
		interview.setJobId(interviewerDto.getJobId());
		interview.setInterviewStatus(interviewerDto.getInterviewStatus());
		interview.setInterviewDate(interviewerDto.getInterviewDate());
		
		return interview;
	}
}
