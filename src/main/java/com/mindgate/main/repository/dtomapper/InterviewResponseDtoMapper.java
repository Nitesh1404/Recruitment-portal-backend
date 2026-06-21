package com.mindgate.main.repository.dtomapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.dto.InterviewResponseDto;

public class InterviewResponseDtoMapper implements RowMapper<InterviewResponseDto> {

	@Override
	public InterviewResponseDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		String interviewId = rs.getString("interview_id");
		String candidateName = rs.getString("candidate_name");
		String jobName = rs.getString("job_title");
		String interviewerName = rs.getString("employee_name");
		String interviewStatus = rs.getString("interview_status");
		LocalDate interviewDate = rs.getDate("interview_date").toLocalDate();
		String meetLink = rs.getString("meet_link");

		InterviewResponseDto interviewResponseDto = new InterviewResponseDto(interviewId, candidateName, jobName,
				interviewerName, interviewStatus, interviewDate, meetLink);

		return interviewResponseDto;
	}

}
