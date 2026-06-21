package com.mindgate.main.repository.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.domain.Candidate;

import lombok.extern.slf4j.Slf4j;
@Slf4j
public class CandidateRowMapper implements RowMapper<Candidate> {

	@Override
	public Candidate mapRow(ResultSet rs, int rowNum) throws SQLException {

		String candidate_id = rs.getString("candidate_id");
		String job_id = rs.getString("job_id");
		String name = rs.getString("name");
		String email = rs.getString("email");
		int phoneNumber = rs.getInt("phone_number");
		String skill1 = rs.getString("skill_1");
		String skill2 = rs.getString("skill_2");
		String skill3 = rs.getString("skill_3");
		String skill4 = rs.getString("skill_4");
		String graduationStream = rs.getString("graduation_stream");
		String postGraduationStream = rs.getString("postgraduation_stream");
		int graduationPassOutYear = rs.getInt("graduation_passout_year");
		int postGraduationPassOutYear = rs.getInt("postgraduation_passout_year");
		
		int experience = rs.getInt("experience");
		double sscPercentage = rs.getDouble("ssc_percentage");
		double hscPercentage = rs.getDouble("hsc_percentage");
		double garduationCgpa = rs.getDouble("garduation_cgpa");
		double postGraduationCgpa = rs.getDouble("postgraduation_cgpa");
		String isShortlist = rs.getString("is_shortlist");
		double salaryOffered = rs.getDouble("salary_offered");

		Candidate candidate = new Candidate(candidate_id, job_id, name, email, phoneNumber, skill1, skill2,
				skill3, skill4, graduationStream, postGraduationStream, graduationPassOutYear,
				postGraduationPassOutYear, experience, sscPercentage, hscPercentage, garduationCgpa,
				postGraduationCgpa, isShortlist, salaryOffered, email, email);

		log.info(candidate.toString());
		return candidate;
	}

}
