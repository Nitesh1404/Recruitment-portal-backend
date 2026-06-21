package com.mindgate.main.repository.dtomapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import org.springframework.jdbc.core.RowMapper;

import com.mindgate.main.dto.JobForPmDto;

public class JobForPmDtoMapper implements RowMapper<JobForPmDto>{
	
	@Override
	public JobForPmDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		String jobId= rs.getString("job_id");
        String jobTitle= rs.getString("job_title") ;
        String projectName= rs.getString("project_name");
        String teamLeadName= rs.getString("teamlead_name");
        String skill1= rs.getString("skill_1");
        String skill2= rs.getString("skill_2");
        String skill3= rs.getString("skill_3");
        String skill4= rs.getString("skill_4");
        int experience= rs.getInt("experience");
        String isPosted= rs.getString("is_posted");
        String jdStatus= rs.getString("jd_status");
        int openings= rs.getInt("openings");
        String Description= rs.getString("jd_description");
        LocalDate createdDate= null;
        if(rs.getDate("created_date") != null) {
            createdDate= rs.getDate("created_date").toLocalDate();
        }
        
    
        JobForPmDto jobForPm= new JobForPmDto(jobId, jobTitle, projectName, teamLeadName, skill1, skill2, 
                skill3, skill4, experience, isPosted, jdStatus, createdDate, openings, Description);
        
    return jobForPm;
	}
}
