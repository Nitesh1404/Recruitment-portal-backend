package com.mindgate.main.repository.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mindgate.main.domain.Interview;
import com.mindgate.main.dto.InterviewResponseDto;
import com.mindgate.main.dto.InterviewUpdateDto;
import com.mindgate.main.repository.InterviewRepository;
import com.mindgate.main.repository.dtomapper.InterviewResponseDtoMapper;
import com.mindgate.main.repository.rowmapper.InterviewRowMapper;

@Repository
public class InterviewRepositoryImpl implements InterviewRepository{
	
	private JdbcTemplate jdbcTemplate;
	
	//Constructor Injection
	public InterviewRepositoryImpl(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}


	private static final String ADD_NEW_INTERVIEW= "INSERT INTO interview_details VALUES(?, ?, ?, ?, ?, ? , ?)";
	private static final String UPDATE_INTERVIEW_STATUS= "UPDATE interview_details SET interview_status= ? WHERE interview_id=? ";
	private static final String GENERATE_NEXT_ID= "SELECT interview_id_seq.NEXTVAL FROM dual";
	private static final String GET_INTERVIEW_BY_CANDIDATE_ID = "SELECT * FROM interview_details WHERE candidate_id = ? ";
	
	private static final String FOR_INTERVIEW_RESPONSE_DTO_SCHEDULED= "SELECT i.*, j.job_title, c.name AS candidate_name, e.employee_name FROM interview_details i JOIN job_description j ON i.job_id= j.job_id JOIN candidate_details c ON i.candidate_id=c.candidate_id JOIN company_employee_details e ON i.interviewer_id= e.employee_id WHERE i.interviewer_id= ? AND UPPER(interview_status)='SCHEDULED'";
    
    private static final String FOR_INTERVIEW_RESPONSE_DTO_COMPLETED= "SELECT i.*, j.job_title, c.name AS candidate_name, e.employee_name FROM interview_details i JOIN job_description j ON i.job_id= j.job_id JOIN candidate_details c ON i.candidate_id=c.candidate_id JOIN company_employee_details e ON i.interviewer_id= e.employee_id WHERE i.interviewer_id= ? AND interview_status='COMPLETED'";
	
	public String getNextInterviewId() {
		Integer nextId= jdbcTemplate.queryForObject(GENERATE_NEXT_ID, Integer.class);
		return "ITW"+ nextId;
	}
	
	@Override
	public boolean updateInterviewStatus(InterviewUpdateDto interviewUpdateDto) {
		Object[] parameters= {interviewUpdateDto.getInterviewStatus(), interviewUpdateDto.getInterviewId()};
		int count= jdbcTemplate.update(UPDATE_INTERVIEW_STATUS, parameters);
		if(count>0) {
			return true;
		}
		return false;
	}

	@Override
	public boolean addInterview(Interview interview) {
		interview.setInterviewId(getNextInterviewId());
		Object[] parameters= {interview.getInterviewId(), interview.getCandidateId(), interview.getJobId(), 
				interview.getInterviewerId(), interview.getInterviewStatus(), 
				interview.getInterviewDate() , interview.getMeetLink()};
		int count= jdbcTemplate.update(ADD_NEW_INTERVIEW, parameters);
		if(count>0) {
			return true;
		}
		return false;
	}

	@Override
    public List<InterviewResponseDto> getScheduledInterview(String empId) {
        return jdbcTemplate.query(FOR_INTERVIEW_RESPONSE_DTO_SCHEDULED, new InterviewResponseDtoMapper(), empId);
    }
    
    @Override
    public List<InterviewResponseDto> getAllCompletedInterview(String empId) {
        return jdbcTemplate.query(FOR_INTERVIEW_RESPONSE_DTO_COMPLETED, new InterviewResponseDtoMapper(), empId);
    }
	
	public String getInterviewIdByCandidateId(String candidateId) {
		Interview interview = jdbcTemplate.queryForObject(GET_INTERVIEW_BY_CANDIDATE_ID, new InterviewRowMapper() , candidateId);
		System.out.println(interview);
		
		return interview.getInterviewId();
	}
	
}
