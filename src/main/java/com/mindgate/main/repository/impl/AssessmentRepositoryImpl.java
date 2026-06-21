package com.mindgate.main.repository.impl;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mindgate.main.domain.Assessment;
import com.mindgate.main.dto.AssessmentRequestDto;
import com.mindgate.main.dto.AssessmentResponseDto;
import com.mindgate.main.repository.AssessmentRepository;
import com.mindgate.main.repository.dtomapper.AssessmentResponseDtoMapper;

@Repository
public class AssessmentRepositoryImpl implements AssessmentRepository {

	private JdbcTemplate jdbcTemplate;

	// Constructor Injection
	public AssessmentRepositoryImpl(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	// Prepared Statements/ Queries
	private static final String GET_NEXT_ASSESSMENT_ID = "SELECT assessment_id_seq.NEXTVAL FROM dual";
	private static final String ADD_NEW_ASSESSMENT = "INSERT INTO assessment_details VALUES(?, ?, ?, ?, ?, ?)";
	private static final String GET_CREATED_ASSESSMENT_DETAILS = "SELECT a.*, c.name AS candidate_name, e.employee_name AS interviewer_name, j.job_title AS job_title FROM assessment_details a JOIN interview_details i ON a.interview_id= i.interview_id JOIN candidate_details c ON i.candidate_id= c.candidate_id JOIN company_employee_details e ON i.interviewer_id= e.employee_id JOIN job_description j ON i.job_id=j.job_id WHERE a.assessment_id=?";
	private static final String GET_ASSESSMENT_BY_INTERVIEW_ID = "SELECT a.*, c.name AS candidate_name, e.employee_name AS interviewer_name, j.job_title AS job_title FROM assessment_details a JOIN interview_details i ON a.interview_id= i.interview_id JOIN candidate_details c ON i.candidate_id= c.candidate_id JOIN company_employee_details e ON i.interviewer_id= e.employee_id JOIN job_description j ON i.job_id=j.job_id WHERE a.interview_id=?";

	// Method to generate next id
	public String getNextAssessmentId() {
		Integer nextId = jdbcTemplate.queryForObject(GET_NEXT_ASSESSMENT_ID, Integer.class);
		return "ASM" + nextId;
	}

	// Method to add an Assessment record
	@Override
	public String addAssessment(AssessmentRequestDto assessmentRequestDto) {
		assessmentRequestDto.setAssessmentId(getNextAssessmentId());
		Object[] parameters = { assessmentRequestDto.getAssessmentId(), assessmentRequestDto.getInterviewId(),
				assessmentRequestDto.getRating(), assessmentRequestDto.getStrength(),
				assessmentRequestDto.getWeakness(), assessmentRequestDto.getResult() };
		int count = jdbcTemplate.update(ADD_NEW_ASSESSMENT, parameters);
		if (count > 0) {
			return assessmentRequestDto.getAssessmentId();
		}
		return null;
	}

	@Override
	public AssessmentResponseDto getAssessmentWithDetails(String assessmentId) {
		return jdbcTemplate.queryForObject(GET_CREATED_ASSESSMENT_DETAILS, new AssessmentResponseDtoMapper(),
				assessmentId);
	}

	@Override
	public AssessmentResponseDto getAssessmentByInterviewId(String interviewId) {
		return jdbcTemplate.queryForObject(GET_ASSESSMENT_BY_INTERVIEW_ID, new AssessmentResponseDtoMapper(),
				interviewId);
	}
}
