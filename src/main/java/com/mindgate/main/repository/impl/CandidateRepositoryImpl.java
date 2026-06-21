package com.mindgate.main.repository.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mindgate.main.domain.Candidate;
import com.mindgate.main.domain.Job;
import com.mindgate.main.dto.CandidateDto;
import com.mindgate.main.dto.SelectedCandidateReportDTO;
import com.mindgate.main.repository.CandidateRepository;
import com.mindgate.main.repository.dtomapper.CandidateDtoMapper;
import com.mindgate.main.repository.dtomapper.SelectedCandidateReportDTOMapper;

@Repository
public class CandidateRepositoryImpl implements CandidateRepository {

	private JdbcTemplate jdbcTemplate;

	// Constructor Injection
	public CandidateRepositoryImpl(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	private static final String GET_ALL_PREVIOUS_CANDIDATE = "SELECT c.* ,j.job_id , j.job_title , j.skill_1 AS jobSkill1 , j.skill_2 AS jobSkill2 ,j.skill_3 AS jobSkill3 , j.skill_4 AS jobSkill4 , j.experience , j.is_posted , j.created_date , j.jd_description , j.openings , j.jd_status FROM candidate_details c JOIN job_description j ON c.job_id = j.job_id WHERE UPPER(c.is_shortlisted) = 'NO' ";
	
	private static final String SELECT_ALL_FILTER_CANDIDATE = "SELECT C.*,j.job_id , j.job_title , j.skill_1 AS jobSkill1 , j.skill_2 AS jobSkill2 ,j.skill_3 AS jobSkill3 , j.skill_4 AS jobSkill4 , j.experience , j.is_posted , j.created_date , j.jd_description , j.openings , j.jd_status FROM candidate_details c INNER JOIN job_description j ON c.job_id = j.job_id WHERE (UPPER(c.skill_1) in(?,?,?,?) OR UPPER(c.skill_2) in(?,?,?,?) OR UPPER(c.skill_3) in(?,?,?,?) OR UPPER(c.skill_4)  in (?,?,?,?)) AND c.candidate_id not in (SELECT candidate_id FROM interview_details)";
	


	private static final String ADD_CANDIDATE = "INSERT INTO candidate_details VALUES(CONCAT('CAN' , candidate_id_seq.NEXTVAL) , ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";


	private static final String GET_ALL_SELECTED_CANDIDATE = "SELECT c.* ,j.job_id , j.job_title , j.skill_1 AS jobSkill1 , j.skill_2 AS jobSkill2 ,j.skill_3 AS jobSkill3 , j.skill_4 AS jobSkill4 , j.experience , j.is_posted , j.created_date , j.jd_description , j.openings , j.jd_status FROM candidate_details c JOIN interview_details v on c.candidate_id = v.candidate_id JOIN assessment_details a on a.interview_id = v.interview_id JOIN job_description j on c.job_id = j.job_id WHERE UPPER(a.result) = 'SELECTED' AND UPPER(c.is_employee) != 'YES' ";

	private static final String SENT_SELECTION_MAIL = "UPDATE candidate_details SET selection_mail_sent = 'YES' WHERE candidate_id = ?";
	private static final String SENT_INVITATION_MAIL = "UPDATE candidate_details SET invitation_mail_sent = 'YES' WHERE candidate_id = ?";
	
	private static final String GET_CANDIDATE_BY_ID = "SELECT c.* ,j.job_id , j.job_title , j.skill_1 AS jobSkill1 , j.skill_2 AS jobSkill2 ,j.skill_3 AS jobSkill3 , j.skill_4 AS jobSkill4 , j.experience , j.is_posted , j.created_date , j.jd_description , j.openings , j.jd_status FROM candidate_details c INNER JOIN job_description j ON c.job_id = j.job_id WHERE c.candidate_id = ?";
	
	private static final String GENERATE_CANDIDATE_ID = "SELECT  CONCAT('CAN',candidate_id_seq.NEXTVAL) FROM DUAL";
	private static final String UPDATE_SHORTLISTED_CANDIDATE = "UPDATE candidate_details SET is_shortlisted = 'YES' WHERE candidate_id = ?";
	
	private static final String REPORT_OF_SELECTED_CANDIDATE = "SELECT c.candidate_id , c.name,c.email,c.phone_number,c.experience,d.job_title FROM candidate_details c JOIN interview_details v on c.candidate_id = v.candidate_id JOIN assessment_details a on a.interview_id = v.interview_id JOIN job_description d on c.job_id = d.job_id WHERE a.result = 'SELECTED' AND UPPER(c.is_employee) != 'YES'";

	private static final String UPDATE_CANDIDATE_ISEMPLOYEE = "UPDATE candidate_details SET is_employee = 'YES' WHERE candidate_id = ? ";
	
	// Method to generate next id
	public String generateCandidateId() {
		return jdbcTemplate.queryForObject((GENERATE_CANDIDATE_ID), String.class);
	}

	// Method to get a candidate record by candidate id
	@Override
	public CandidateDto getCandidateById(String candidateId) {
		CandidateDtoMapper candidateDtoMapper = new CandidateDtoMapper();
		CandidateDto candidateDto = jdbcTemplate.queryForObject(GET_CANDIDATE_BY_ID, candidateDtoMapper, candidateId);

		return candidateDto;
	}

	// Method to get a list of candidates, filtered by skills matching to skill
	// required for a particular Job
	@Override
	public List<CandidateDto> filterCandidate(Job jobDomain) {
		
		String skill1 = jobDomain.getSkill1().toUpperCase();
		String skill2 = jobDomain.getSkill2().toUpperCase();
		String skill3 = jobDomain.getSkill3();
		String skill4 = jobDomain.getSkill4();
		
		if(skill3 !=null ) {
			skill3.toUpperCase();
		}
		if(skill4 != null) {
			skill4.toUpperCase();
		}

		Object[] parameters = {skill1, skill2, skill3, skill4 , skill1, skill2, skill3, skill4 , skill1, skill2, skill3, skill4 , skill1, skill2, skill3, skill4 };

		
		System.out.println(jobDomain);
		System.out.println(skill1);
		System.out.println(skill2);
		System.out.println(skill3);
		System.out.println(skill4);
		
		System.out.println(jdbcTemplate.query(SELECT_ALL_FILTER_CANDIDATE, new CandidateDtoMapper(), parameters));
		
		
		return jdbcTemplate.query(SELECT_ALL_FILTER_CANDIDATE, new CandidateDtoMapper(), parameters);
	}

	// Method to add an candidate record
	@Override
	public boolean addCandidate(Candidate candidateDomain) {
		
		try {
			String jobId = candidateDomain.getJobId();
			String candidateName = candidateDomain.getCandidateName();
			String email = candidateDomain.getEmail();
			long phoneNumber = candidateDomain.getPhoneNumber();
			
			String skill1 = candidateDomain.getSkill1().toUpperCase();
			String skill2 = candidateDomain.getSkill2().toUpperCase();
			
			String skill3 = "";
			
			if(skill3.length() >= 1) {
				skill3 = candidateDomain.getSkill3().toUpperCase();
			}
			
			String skill4 = "";
			if(skill4.length() >= 1) {
				skill4 = candidateDomain.getSkill3().toUpperCase();
			}
			
			String graduationStream = candidateDomain.getGraduationStream();
			String postgradutationStream = candidateDomain.getPostGraduationStream();
			int graduationPassingYear = candidateDomain.getGraduationPassingYear();
			int postGraduationPassingYear = candidateDomain.getPostGraduationPassingYear();
			int experience = candidateDomain.getExperience();
			double sscPercentage = candidateDomain.getSscPercentage();
			double hscPercentage = candidateDomain.getHscPercentage();
			double graduationCGPA = candidateDomain.getGraduationCGPA();
			double postgraduationCGPA = candidateDomain.getPostGraduationCGPA();

			Object[] parameters = { jobId, candidateName, email, phoneNumber, skill1, skill2, skill3, skill4,
					graduationStream, postgradutationStream, graduationPassingYear, postGraduationPassingYear,
					experience, sscPercentage, hscPercentage, graduationCGPA, postgraduationCGPA, "NO", 0, "NO", "NO" , "NO" };
			
			int count = jdbcTemplate.update(ADD_CANDIDATE, parameters);
			
			if (count > 0) {
				return true;
			}

		} catch (DuplicateKeyException e) {
			System.out.println(e.getMessage());
			return false;
		}
		
		return false;
		
	}


	@Override
	public boolean updateIsSelectionMailSent(String candidateId) {
		int count = jdbcTemplate.update(SENT_SELECTION_MAIL, candidateId);
		if (count > 0) {
			return true;
		}
		return false;
	}


	@Override
	public boolean updateIsInvitationMailSent(String candidateId) {
		int count = jdbcTemplate.update(SENT_INVITATION_MAIL, candidateId);
		if (count > 0) {
			return true;
		}
		return false;
	}


	@Override
	public boolean updateIsShortlisted(Candidate candidateDomain) {
		int count = jdbcTemplate.update(UPDATE_SHORTLISTED_CANDIDATE, candidateDomain.getCandidateId());
		if (count > 0) {
			return true;
		}
		return false;
	}


	@Override
	public List<CandidateDto> getAllSelectedCandidate() {
		return jdbcTemplate.query(GET_ALL_SELECTED_CANDIDATE, new CandidateDtoMapper());
	}

	@Override
	public List<CandidateDto> getAllCandidate() {
		return jdbcTemplate.query(GET_ALL_PREVIOUS_CANDIDATE, new CandidateDtoMapper());
	}
	
	@Override
	public List<SelectedCandidateReportDTO> getAllCandidateForReport() {
		
		return jdbcTemplate.query(REPORT_OF_SELECTED_CANDIDATE, new SelectedCandidateReportDTOMapper());
	}
	
	@Override
	public boolean updateCandidate(String candidateId) {
		int count = jdbcTemplate.update(UPDATE_CANDIDATE_ISEMPLOYEE , candidateId);
		if(count > 0)  return true;
		
		return false;
	}

}
