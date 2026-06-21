package com.mindgate.main.repository.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.domain.Assessment;

public class AssessmentRowMapper implements RowMapper<Assessment>{

	@Override
	public Assessment mapRow(ResultSet rs, int rowNum) throws SQLException {
		 String assessmentId = rs.getString("assessment_id");
		 String interviewId = rs.getString("interview_id");
		 int rating = rs.getInt("rating");
		 String strength = rs.getString("strength")	;
		 String weakness = rs.getString("weakness");
		 String result= rs.getString("result");
		Assessment assessmentDetailsDomain = new Assessment(assessmentId, interviewId, rating, strength, weakness, result);
		return assessmentDetailsDomain;
	}

}
