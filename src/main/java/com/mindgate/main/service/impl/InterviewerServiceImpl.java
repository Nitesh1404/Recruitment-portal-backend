package com.mindgate.main.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mindgate.main.domain.Assessment;
import com.mindgate.main.domain.Interview;
import com.mindgate.main.dto.AssessmentRequestDto;
import com.mindgate.main.dto.AssessmentResponseDto;
import com.mindgate.main.dto.InterviewResponseDto;
import com.mindgate.main.dto.InterviewUpdateDto;
import com.mindgate.main.repository.AssessmentRepository;
import com.mindgate.main.repository.CandidateRepository;
import com.mindgate.main.repository.EmployeeRepository;
import com.mindgate.main.repository.InterviewRepository;
import com.mindgate.main.repository.JobRepository;
import com.mindgate.main.repository.ProjectRepository;
import com.mindgate.main.service.InterviewerService;

@Service
public class InterviewerServiceImpl implements InterviewerService{

	ProjectRepository projectRepository;
	JobRepository jobRepository;
	CandidateRepository candidateRepository;
	EmployeeRepository employeeRepository;
	AssessmentRepository assessmentRepository;
	InterviewRepository interviewRepository;
	
	//Constructor Injection
	public InterviewerServiceImpl(ProjectRepository projectRepository, JobRepository jobRepository,
			CandidateRepository candidateRepository, EmployeeRepository employeeRepository,
			AssessmentRepository assessmentRepository, InterviewRepository interviewRepository) {
		super();
		this.projectRepository = projectRepository;
		this.jobRepository = jobRepository;
		this.candidateRepository = candidateRepository;
		this.employeeRepository = employeeRepository;
		this.assessmentRepository = assessmentRepository;
		this.interviewRepository = interviewRepository;
	}
	
	@Override
	public AssessmentResponseDto addNewAssessment(AssessmentRequestDto assessmentRequestDto) {
		String assessmentId= assessmentRepository.addAssessment(assessmentRequestDto);
		if(assessmentId == null) {
			return null;
		}
		AssessmentResponseDto assessmentResponseDto= assessmentRepository.getAssessmentWithDetails(assessmentId);
		if(assessmentResponseDto != null) {
			InterviewUpdateDto interviewUpdateDto= new InterviewUpdateDto(assessmentRequestDto.getInterviewId(), "COMPLETED");
			if(!(interviewRepository.updateInterviewStatus(interviewUpdateDto))) {
				return null;
			}
		}
		return assessmentResponseDto;
	}
	
	@Override
	public AssessmentResponseDto getAssessmentByInterviewId(String interviewId) {
		return assessmentRepository.getAssessmentByInterviewId(interviewId);
	}
	
	@Override
    public List<InterviewResponseDto> getAllScheduledInterviews(String interviewerId){
        return interviewRepository.getScheduledInterview(interviewerId);
    }
    
    @Override
    public List<InterviewResponseDto> getAllCompletedInterviews(String interviewerId){
        return interviewRepository.getAllCompletedInterview(interviewerId);
    }
	
	@Override
	public boolean updateAvailability(String empId, boolean flag) {
		return employeeRepository.updateInterviewerAvailability(empId, flag);
	}
	
	
	
}
