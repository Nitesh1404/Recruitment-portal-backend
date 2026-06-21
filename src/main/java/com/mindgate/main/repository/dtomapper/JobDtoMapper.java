package com.mindgate.main.repository.dtomapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.dto.JobDto;

public class JobDtoMapper implements RowMapper<JobDto>{

	@Override
	public JobDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		
		String jobId= rs.getString("job_id");
		String jobTitle= rs.getString("job_title");
		String skill1= rs.getString("skill_1");
		String skill2= rs.getString("skill_2");
		String skill3= rs.getString("skill_3");
		String skill4= rs.getString("skill_4");
		int experience= rs.getInt("experience");
		String isPosted = rs.getString("is_posted");
		LocalDate createdDate = null;
		if(rs.getDate("created_date") != null) {
			createdDate = rs.getDate("created_date").toLocalDate();
		}
		
		int openings= rs.getInt("openings");
		String jobDescription = rs.getString("jd_description");
		String jdStatus = rs.getString("jd_status");
		
		JobDto jobDto= new JobDto(jobId, jobTitle, skill1, skill2, skill3, skill4, experience,isPosted ,createdDate, openings,jobDescription , jdStatus);
		
		return jobDto;
	}

	
}
