package com.mindgate.main.repository.dtomapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.dto.InterviewUpdateDto;

public class InterviewUpdateDtoMapper implements RowMapper<InterviewUpdateDto>{

	@Override
	public InterviewUpdateDto mapRow(ResultSet rs, int rowNum) throws SQLException {

		String interviewId= rs.getString("interview_id");
		String interviewStatus= rs.getString("interview_status");
				
		InterviewUpdateDto interviewUpdateDto= new InterviewUpdateDto(interviewId, interviewStatus);
		return interviewUpdateDto;
	}
	
	
	
}
