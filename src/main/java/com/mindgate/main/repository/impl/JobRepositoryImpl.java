package com.mindgate.main.repository.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mindgate.main.domain.Job;
import com.mindgate.main.dto.JobDto;
import com.mindgate.main.dto.JobForPmDto;
import com.mindgate.main.repository.JobRepository;
import com.mindgate.main.repository.dtomapper.JobDtoMapper;
import com.mindgate.main.repository.dtomapper.JobForPmDtoMapper;
import com.mindgate.main.repository.rowmapper.JobRowMapper;

@Repository
public class JobRepositoryImpl implements JobRepository {

	private JdbcTemplate jdbcTemplate;

	// Constructor Injection
	public JobRepositoryImpl(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	// Prepared Statements/ Queries
	private static final String GENERATE_JOB_ID = "SELECT job_id_seq.NEXTVAL FROM dual";
	private static final String GET_JOB_BY_ID = "SELECT * FROM job_description WHERE job_id = ?";
	private static final String UPDATE_JOB_DESCRIPTION = "UPDATE job_description SET is_posted = 'yes' WHERE job_id = ?";
	private static final String GET_ALL_JOB_FOR_HR = "SELECT * FROM job_description WHERE jd_status = 'forwarded to hr' OR jd_status = 'FORWARDED_TO_HR' ";
	private static final String GET_ALL_POSTED_JOB = "SELECT * FROM job_description WHERE is_posted = 'yes' AND openings > 0";
	private static final String UPDATE_JOB_FOR_TL = "UPDATE job_description SET job_title=? ,skill_1=?,skill_2=?,skill_3=?,skill_4=?,experience=?,openings=?,jd_description =?WHERE job_id=?";
	private static final String UPDATE_OPENINGS = "UPDATE job_description SET openings=? WHERE job_id=?";
	private static final String UPDATE_JD_STATUS = "UPDATE job_description SET jd_status=? WHERE job_id=?";
	private static final String GET_JOB_OPENINGS = "SELECT openings FROM job_description WHERE job_id=?";
	private static final String GET_PM_BY_JOB = "SELECT p.project_manager_id FROM job_description j JOIN project_details p ON j.project_id= p.project_id WHERE job_id=?";

	private static final String GET_PENDING_JOBS_PM = "SELECT j.*, p.project_name AS project_name, ce.employee_name AS teamlead_name FROM company_employee_details e JOIN project_details p ON e.project_id= p.project_id JOIN job_description j ON e.project_id= j.project_id JOIN company_employee_details ce ON j.teamlead_id= ce.employee_id WHERE e.employee_id=? AND j.jd_status='PENDING'";
	private static final String GET_TERMINATED_JOBS_PM = "SELECT j.*, p.project_name AS project_name, ce.employee_name AS teamlead_name FROM company_employee_details e JOIN project_details p ON e.project_id= p.project_id JOIN job_description j ON e.project_id= j.project_id JOIN company_employee_details ce ON j.teamlead_id= ce.employee_id WHERE e.employee_id=? AND j.jd_status='TERMINATED'";
	private static final String GET_FORWARDED_JOBS_PM = "SELECT j.*, p.project_name AS project_name, ce.employee_name AS teamlead_name FROM company_employee_details e JOIN project_details p ON e.project_id= p.project_id JOIN job_description j ON e.project_id= j.project_id JOIN company_employee_details ce ON j.teamlead_id= ce.employee_id WHERE e.employee_id=? AND j.jd_status ='FORWARDED_TO_HR'";

	private static final String GET_ALL_JOB_FOR_TL = "select * from job_description where teamlead_Id= ?";

	private static final String ADD_JOB = "INSERT INTO job_description(job_id,project_id,teamlead_id,job_title,skill_1,skill_2,skill_3,skill_4,experience,is_posted,jd_status,created_date,openings , jd_description)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	public static final String SELECT_ONE_JOB_TL = "SELECT * FROM job_description WHERE job_id = ?";

	public String getNextJobId() {
		Integer nextVal = jdbcTemplate.queryForObject(GENERATE_JOB_ID, Integer.class);
		return "JB" + nextVal;
	}

	@Override
	public JobDto getJobById(String jobId) {
		JobDto jobDto = jdbcTemplate.queryForObject(GET_JOB_BY_ID, new JobDtoMapper(), jobId);
		return jobDto;
	}

	@Override
	public boolean postJobDescription(String jobId) {
		int count = jdbcTemplate.update(UPDATE_JOB_DESCRIPTION, jobId);
		if (count > 0) {
			return true;
		}
		return false;
	}

	@Override
	public List<JobDto> getAllJobsForHr() {
		return jdbcTemplate.query(GET_ALL_JOB_FOR_HR, new JobDtoMapper());
	}

	@Override
	public List<JobDto> getAllPostedJobs() {
		return jdbcTemplate.query(GET_ALL_POSTED_JOB, new JobDtoMapper());
	}

	@Override
	public String updateJob(JobDto jobDto) {
		try {
			if (getJobById(jobDto.getJobId()) != null) {
				Object[] parameters = { jobDto.getJobTitle(), jobDto.getSkill1(), jobDto.getSkill2(),
						jobDto.getSkill3(), jobDto.getSkill4(), jobDto.getExperience(), jobDto.getOpenings(),
						jobDto.getJobDescription(), jobDto.getJobId() };
				int count = jdbcTemplate.update(UPDATE_JOB_FOR_TL, parameters);
				if (count > 0) {
					return jobDto.getJobId();
				}
			}
		} catch (NumberFormatException e) {
			System.out.println(e.getMessage());
		}
		return null;

	}

	@Override
	public boolean updateOpenings(String jobId, int opening) {
		Object[] parameters = { opening, jobId };
		int count = jdbcTemplate.update(UPDATE_OPENINGS, parameters);
		if (count > 0) {
			return true;
		}
		return false;
	}

	@Override
	public boolean updateJdStatus(String jobId, String status) {
		Object[] parameters = { status, jobId };
		int count = jdbcTemplate.update(UPDATE_JD_STATUS, parameters);
		if (count > 0) {
			return true;
		}
		return false;
	}

	@Override
	public List<JobForPmDto> getJobsForPm(String pmId) {
		return jdbcTemplate.query(GET_PENDING_JOBS_PM, new JobForPmDtoMapper(), pmId);
	}

	@Override
	public List<JobForPmDto> getTerminatedForPm(String pmId) {

		return jdbcTemplate.query(GET_TERMINATED_JOBS_PM, new JobForPmDtoMapper(), pmId);
	}

	@Override
	public List<JobForPmDto> getForwardedForPm(String pmId) {

		return jdbcTemplate.query(GET_FORWARDED_JOBS_PM, new JobForPmDtoMapper(), pmId);
	}

	@Override
	public String getPmbyJobId(String jobId) {
		return jdbcTemplate.queryForObject(GET_PM_BY_JOB, String.class, jobId);
	}

	@Override
	public int getJobOpenings(String jobId) {
		return jdbcTemplate.queryForObject(GET_JOB_OPENINGS, Integer.class, jobId);
	}

	@Override
	public List<JobDto> getAllJob(String teamLeadId) {
		return jdbcTemplate.query(GET_ALL_JOB_FOR_TL, new JobDtoMapper(), teamLeadId);
	}

	@Override
	public String addJob(Job jobDescription) {
		
		jobDescription.setJobId(getNextJobId());
		jobDescription.setCreatedDate(LocalDate.now());
		jobDescription.setJdStatus("PENDING");
		jobDescription.setIsPosted("NO");
		
		
		Object[] parameters = { jobDescription.getJobId(), jobDescription.getProjectId(),
				jobDescription.getTeamLeadId(), jobDescription.getJobTitle(), jobDescription.getSkill1().toUpperCase(),
				jobDescription.getSkill2().toUpperCase(), jobDescription.getSkill3().toUpperCase(), jobDescription.getSkill4().toUpperCase(),
				jobDescription.getExperience(), jobDescription.getIsPosted(), jobDescription.getJdStatus(),
				jobDescription.getCreatedDate(), jobDescription.getOpenings(), jobDescription.getJobDescription() };
		
		int count = jdbcTemplate.update(ADD_JOB, parameters);
		if (count > 0) {
			return jobDescription.getJobId();
		}
		return null;
	}

	@Override
	public Job getJobByJobIdForTl(String jobId) {
		return jdbcTemplate.queryForObject(SELECT_ONE_JOB_TL, new JobRowMapper(), jobId);
	}

}
