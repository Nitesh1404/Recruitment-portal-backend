package com.mindgate.main.repository.dtomapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.dto.AssessmentResponseDto;

public class AssessmentResponseDtoMapper implements RowMapper<AssessmentResponseDto>{

	@Override
	public AssessmentResponseDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		
		String assessmentId= rs.getString("assessment_id");
		String jobName= rs.getString("job_title");
		String interviewerName= rs.getString("interviewer_name");
		String candidateName= rs.getString("candidate_name") ;
		int rating= rs.getInt("rating");
		String strength= rs.getString("strength");
		String weakness= rs.getString("weakness");
		String result= rs.getString("result");
		
		AssessmentResponseDto assessmentResponseDto= new AssessmentResponseDto(assessmentId, jobName, interviewerName, 
				candidateName, rating, strength, weakness, result);
		
		return assessmentResponseDto;
	}
}
