package com.mindgate.main.service.impl;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ResourceUtils;

import com.mindgate.main.constant.EmailResponse;
import com.mindgate.main.domain.Employee;
import com.mindgate.main.domain.Interview;
import com.mindgate.main.dto.AssessmentResponseDto;
import com.mindgate.main.dto.CandidateDto;
import com.mindgate.main.dto.EmployeeDto;
import com.mindgate.main.dto.InterviewerDto;
import com.mindgate.main.dto.JobDto;
import com.mindgate.main.dto.ProjectDto;
import com.mindgate.main.dto.ProjectUpdateDto;
import com.mindgate.main.dto.SelectedCandidateReportDTO;
import com.mindgate.main.repository.AssessmentRepository;
import com.mindgate.main.repository.CandidateRepository;
import com.mindgate.main.repository.EmployeeRepository;
import com.mindgate.main.repository.InterviewRepository;
import com.mindgate.main.repository.JobRepository;
import com.mindgate.main.repository.ProjectRepository;
import com.mindgate.main.repository.mapper.EmployeeMapper;
import com.mindgate.main.repository.mapper.InterviewerMapper;
import com.mindgate.main.service.HrService;
import com.mindgate.main.service.ProjectManagerService;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@Service
public class HrServiceImpl implements HrService {

	private InterviewRepository interviewRepository;
	private AssessmentRepository assessmentRepository;
	private EmployeeRepository employeeRepository;
	private ProjectRepository projectRepository;
	private JavaMailSender javaMailSender;
	private CandidateRepository candidateRepository;
	private JobRepository jobRepository;
	private InterviewSchedulerService interviewSchedulerService;

	public HrServiceImpl(InterviewRepository interviewRepository, AssessmentRepository assessmentRepository,
			EmployeeRepository employeeRepository, ProjectRepository projectRepository, JavaMailSender javaMailSender,
			CandidateRepository candidateRepository, JobRepository jobRepository,
			InterviewSchedulerService interviewSchedulerService) {
		super();
		this.interviewRepository = interviewRepository;
		this.assessmentRepository = assessmentRepository;
		this.employeeRepository = employeeRepository;
		this.projectRepository = projectRepository;
		this.javaMailSender = javaMailSender;
		this.candidateRepository = candidateRepository;
		this.jobRepository = jobRepository;
		this.interviewSchedulerService = interviewSchedulerService;
	}

	@Override
	public AssessmentResponseDto getAssessment(String candidateId) {
		String interviewId = interviewRepository.getInterviewIdByCandidateId(candidateId);
		return assessmentRepository.getAssessmentByInterviewId(interviewId);
	}

	@Override
	@Transactional
	public String addCandidateAsEmplloyee(EmployeeDto employeeDto, String jobId) {
		JobDto jobDto = jobRepository.getJobById(jobId);
		int openings = jobDto.getOpenings();

		if (openings > 0) {

			employeeDto.setProjectId(projectRepository.getProjectIdByJobId(jobId));
			employeeDto.setManagerId(employeeRepository.getManagerIdByprojectId(employeeDto.getProjectId()));

			String employeeId = employeeRepository
					.addEmployeeDetails(EmployeeMapper.mapToEmployeeDto(employeeDto, new Employee()));

			if (employeeId != null) {
				ProjectDto projectDto = projectRepository.getProjectById(employeeDto.getProjectId());

				long salary = employeeDto.getSalary();
				double remainingBudget = projectDto.getRemainingBudget() - salary;

				ProjectUpdateDto projectUpdateDto = new ProjectUpdateDto(employeeDto.getProjectId(), remainingBudget);
				projectRepository.updateRemainingBudget(projectUpdateDto);

				openings -= 1;
				jobRepository.updateOpenings(jobId, openings);

				if (openings <= 0) {
					jobRepository.updateJdStatus(jobId, "TERMINATED");
				}

				return employeeId;
			}
		} else {
			String employeeId = employeeRepository
					.addEmployeeDetails(EmployeeMapper.mapToEmployeeDto(employeeDto, new Employee()));

			return employeeId;
		}

		return null;

	}

	@Override
	public List<EmployeeDto> getInterviewer() {
		return employeeRepository.getInterviewer();
	}


	public boolean sendMail(String toEmail, String subject, String body) {
		try {
			SimpleMailMessage mailMessage = new SimpleMailMessage();
//			mailMessage.setFrom("nitesh.kanojia@mindgate.in");
			mailMessage.setTo(toEmail);
			mailMessage.setSubject(subject);
			mailMessage.setText(body);

			javaMailSender.send(mailMessage);
			return true;
		} catch (Exception e) {

			System.out.println(e);
			return false;
		}

	}

	public boolean generateReport() {
		String path = "D:\\CandidateReports\\";

		try {
			List<SelectedCandidateReportDTO> candidateList = candidateRepository.getAllCandidateForReport();

			System.out.println("candidateRepositoryImpl.getAllSelectedCandidate()"
					+ candidateRepository.getAllSelectedCandidate());

			// Load file and compile it
			File file = ResourceUtils.getFile("classpath:candidate_details.jrxml");

			// Compile - Check
			JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

			// Data for your report
			JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(candidateList);

			// Parameters - Created by , Edited by
			Map<String, Object> parameters = new HashMap<>();
			parameters.put("createdBy", "priti");

			// creating timestamp to add at last of file name
			String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

			// collect Datasource + param + compiled report format
			JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);

			// Report Generate
			JasperExportManager.exportReportToPdfFile(jasperPrint, path + "selectedCandidate" + timestamp + ".pdf");
			return true;

		} catch (FileNotFoundException | JRException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	@Override
	@Transactional
	public boolean scheduleInterview(InterviewerDto interviewerDto) {
//        Interview interview = InterviewerMapper.mapToInterview(interviewerDto, new Interview());

		CandidateDto candidateDto = candidateRepository.getCandidateById(interviewerDto.getCandidateId());
		String email = candidateDto.getEmail();

		LocalDate interviewDate = interviewerDto.getInterviewDate();

		ZonedDateTime startDate = interviewDate.atTime(10, 0).atZone(ZoneId.of("Asia/Kolkata"));
		ZonedDateTime endDate = startDate.plusMinutes(30);

		String meetLink;
		try {
			meetLink = interviewSchedulerService.scheduleInterview(email, startDate, endDate);
		} catch (Exception e) {
			throw new RuntimeException("Google Meet Creation failed: " + e.getMessage());
		}

		Interview interview = InterviewerMapper.mapToInterview(interviewerDto, new Interview());
		interview.setMeetLink(meetLink);

		boolean isInterviewScheduled = interviewRepository.addInterview(interview);

		if (isInterviewScheduled) {
			String subject = EmailResponse.INTERVIEW_SUBJECT;
			String body = EmailResponse.INTERVIEW_BODY.replace("[candidate_name]", candidateDto.getCandidateName())
					.replace("[meet_link]", meetLink).replace("[date]", String.valueOf(interview.getInterviewDate()));

			if(sendMail(email, subject, body))
				return true;
			
		}

		return false;
	}

}
