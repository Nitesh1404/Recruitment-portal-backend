package com.mindgate.main.service;

import java.util.List;import com.mindgate.main.domain.Interview;
import com.mindgate.main.dto.AssessmentRequestDto;
import com.mindgate.main.dto.AssessmentResponseDto;
import com.mindgate.main.dto.EmployeeDto;
import com.mindgate.main.dto.InterviewerDto;

public interface HrService {
	public AssessmentResponseDto getAssessment(String candidateId);
	public String addCandidateAsEmplloyee(EmployeeDto employeeDto , String jobId);
	public List<EmployeeDto> getInterviewer();
	boolean scheduleInterview(InterviewerDto interviewerDto);
	boolean sendMail(String toEmail ,String subject , String body);
	public boolean generateReport();
	
}
