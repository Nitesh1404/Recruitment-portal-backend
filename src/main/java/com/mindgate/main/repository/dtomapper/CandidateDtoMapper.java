package com.mindgate.main.repository.dtomapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.dto.CandidateDto;
import com.mindgate.main.dto.JobDto;

public class CandidateDtoMapper implements RowMapper<CandidateDto> {
	@Override
	public CandidateDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		JobDto jobDto = new JobDto();
		String candidateId = rs.getString("candidate_id");
		String candidateName = rs.getString("name");
		jobDto.setJobId(rs.getString("job_id"));
		jobDto.setJobTitle(rs.getString("job_title"));
		jobDto.setSkill1(rs.getString("jobSkill1"));
		jobDto.setSkill2(rs.getString("jobSkill2"));
		jobDto.setSkill3(rs.getString("jobSkill3"));
		jobDto.setSkill4(rs.getString("jobSkill4"));
		jobDto.setExperience(rs.getInt("experience"));
		String email = rs.getString("email");
		long phoneNumber = rs.getLong("phone_number");
		String skill1 = rs.getString("skill_1");
		String skill2 = rs.getString("skill_2");
		String skill3 = rs.getString("skill_3");
		String skill4 = rs.getString("skill_4");

		String graduationStream = rs.getString("graduation_stream");
		String postgradutationStream = rs.getString("postgraduation_stream");
		
		int graduationPassingYear = rs.getInt("graduation_passout_year");
		
		int postGraduationPassingYear = rs.getInt("postgraduation_passout_year");
		
		int experience = rs.getInt("experience");
		double sscPercentage = rs.getDouble("ssc_percentage");
		double hscPercentage = rs.getDouble("hsc_percentage");
		double graduationCGPA = rs.getDouble("graduation_cgpa");
		double postgraduationCGPA = rs.getDouble("postgraduation_cgpa");
		String isShortlisted = rs.getString("is_shortlisted");
		String confirmationMailSent = rs.getString("selection_mail_sent");
		String invitationmailSent = rs.getString("invitation_mail_sent");

		CandidateDto candidateDto = new CandidateDto(candidateId, jobDto, candidateName, email, phoneNumber, skill1,
				skill2, skill3, skill4, graduationStream, postgradutationStream, graduationPassingYear,
				postGraduationPassingYear, experience, sscPercentage, hscPercentage, graduationCGPA, postgraduationCGPA,
				isShortlisted, confirmationMailSent, invitationmailSent);

		return candidateDto;
	}
}
