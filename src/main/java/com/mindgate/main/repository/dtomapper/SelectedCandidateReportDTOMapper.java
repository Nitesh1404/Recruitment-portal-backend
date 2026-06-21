package com.mindgate.main.repository.dtomapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.dto.SelectedCandidateReportDTO;

public class SelectedCandidateReportDTOMapper implements RowMapper<SelectedCandidateReportDTO>{

	@Override
	public SelectedCandidateReportDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
		String candidateId = rs.getString("candidate_id");
		String candidateName = rs.getString("name");
		String email = rs.getString("email");
		Long phoneNumber = rs.getLong("phone_number");
		String jobTitle = rs.getString("job_title");
		int experience = rs.getInt("experience");
		
		SelectedCandidateReportDTO selectedCandidateReportDTO = new SelectedCandidateReportDTO(candidateId, candidateName, email, phoneNumber, jobTitle, experience);
		
		return selectedCandidateReportDTO;
	}
	
}
