package com.mindgate.main.repository.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.domain.Interview;

public class InterviewRowMapper implements RowMapper<Interview> {

	@Override
	public Interview mapRow(ResultSet rs, int rowNum) throws SQLException {
		     String interviewId = rs.getString("interview_id");
	         String candidateId = rs.getString("candidate_id");
	         String jobId = rs.getString("job_id");
	         String interviewerId = rs.getString("interviewer_id");
	         String interviewStatus = rs.getString("interview_status");
	         
	         LocalDate interviewDate = null;
	         
	         if(rs.getDate("interview_date")!= null) {
	        	 interviewDate = rs.getDate("interview_date").toLocalDate();
	         }
	         
	         String meetLink = rs.getString("meet_link");
	         
	         
	         Interview interviewDetailsDomain = new Interview(interviewId, candidateId, jobId, interviewerId, interviewStatus, interviewDate , meetLink);
		
	         return interviewDetailsDomain;
	}

}
