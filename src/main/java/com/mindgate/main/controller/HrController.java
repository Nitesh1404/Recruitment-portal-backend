package com.mindgate.main.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mindgate.main.constant.CandidateConstant;
import com.mindgate.main.constant.EmailResponse;
import com.mindgate.main.constant.JobConstant;
import com.mindgate.main.constant.ResponseConstants;
import com.mindgate.main.domain.Candidate;
import com.mindgate.main.dto.AssessmentResponseDto;
import com.mindgate.main.dto.CandidateDto;
import com.mindgate.main.dto.EmployeeDto;
import com.mindgate.main.dto.InterviewerDto;
import com.mindgate.main.dto.JobDto;
import com.mindgate.main.dto.ResponseDto;
import com.mindgate.main.service.CandidateService;
import com.mindgate.main.service.HrService;
import com.mindgate.main.service.JobService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("hr")
@CrossOrigin("http://localhost:4200")
//@Validated
public class HrController {
	CandidateService candidateService;
	JobService jobService;
	HrService hrService;

	public HrController(CandidateService candidateService, JobService jobService, HrService hrService) {
		this.candidateService = candidateService;
		this.jobService = jobService;
		this.hrService = hrService;
	}

	// 1. To add candidate
	@PostMapping("/addcandidate")
	public ResponseEntity<ResponseDto> addCandidate(@Valid @RequestBody Candidate candidateDetailsDomain) {
		boolean ifAdded = candidateService.addCandidate(candidateDetailsDomain);
		if (ifAdded)
			return ResponseEntity.status(HttpStatus.CREATED)
					.body(new ResponseDto(CandidateConstant.status_201, CandidateConstant.status_201_message));

		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new ResponseDto(CandidateConstant.status_400, CandidateConstant.status_400_message));
	}

	// 2. To get candidateBy id
	@GetMapping("candidate/{candidateId}")
	public ResponseEntity<CandidateDto> getCandidateById(@PathVariable String candidateId) {

		return ResponseEntity.status(HttpStatus.OK).body(candidateService.getCandidateById(candidateId));
	}

	// 3. To Filter candidate based on job
	@GetMapping("filtercandidate/{jobId}")
	public ResponseEntity<List<CandidateDto>> getAllFilterCandidate(@PathVariable String jobId) {

		return ResponseEntity.status(HttpStatus.OK).body(candidateService.filterCandidate(jobId));
	}

	// 4. To get all selected candidate
	@GetMapping("selectedcandidate")
	public ResponseEntity<List<CandidateDto>> getAllSelecetedCandidate() {

		return ResponseEntity.status(HttpStatus.OK).body(candidateService.getAllSelectedCandidate());
	}

	// 5. To get All selected candidate
	@GetMapping("previouscandidate")
	public ResponseEntity<List<CandidateDto>> getAllPreviousCandidate() {

		return ResponseEntity.status(HttpStatus.OK).body(candidateService.getAllCandidate());
	}

	// 6. Send invitation mail
	@GetMapping("mail/selection/{candidateId}")
	public ResponseEntity<ResponseDto> sendSelectionMail(@PathVariable String candidateId) {
		CandidateDto candidateDto = candidateService.getCandidateById(candidateId);
		String candidateName = candidateDto.getCandidateName();
		String jobTitle = candidateDto.getJob().getJobTitle();

		String toEmail = candidateDto.getEmail();
		String subject = EmailResponse.SUBJECT_CONFIRMATION;
		String bodyMessage = EmailResponse.BODY_CONFIRMATION.replace("{candidateName}", candidateName)
				.replace("{jobTitle}", jobTitle);

		boolean isMailSendingDone = hrService.sendMail(toEmail, subject, bodyMessage);

		if (isMailSendingDone && candidateService.sendSelectionMail(candidateId)) {
			return ResponseEntity.status(HttpStatus.OK)
					.body(new ResponseDto(CandidateConstant.status_201, CandidateConstant.Status_201_message_update));
		}

		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new ResponseDto(EmailResponse.STATUS_400, EmailResponse.STATUS_400_MESSAGE));
	}

	// 6. Send invitation mail
	@GetMapping("mail/invitation/{candidateId}")
	public ResponseEntity<ResponseDto> sendInvitationmail(@PathVariable String candidateId) {
		CandidateDto candidateDto = candidateService.getCandidateById(candidateId);
		String candidateName = candidateDto.getCandidateName();
		String jobTitle = candidateDto.getJob().getJobTitle();

		String toEmail = candidateDto.getEmail();
		String subject = EmailResponse.SUBJECT_INVITATION;
		String bodyMessage = EmailResponse.BODY_INVITATION.replace("{candidateName}", candidateName)
				.replace("{jobTitle}", jobTitle);

		boolean isMailSend = hrService.sendMail(toEmail, subject, bodyMessage);

		if (isMailSend && candidateService.sendInvitationMail(candidateId)) {
			return ResponseEntity.status(HttpStatus.OK)
					.body(new ResponseDto(CandidateConstant.status_201, CandidateConstant.Status_201_message_update));
		}

		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new ResponseDto(EmailResponse.STATUS_400, EmailResponse.STATUS_400_MESSAGE));

	}

	// 7. Get all posted jobs (for users purpose)
	@GetMapping("getpostedjob")
	public ResponseEntity<List<JobDto>> getPostedJobs() {

		return ResponseEntity.status(HttpStatus.OK).body(jobService.getAllPostedJobs());
	}

	// 8. Get all Job Request (for HR purpose)
	@GetMapping("jobrequest")
	public ResponseEntity<List<JobDto>> getAllJobRequest() {

		return ResponseEntity.status(HttpStatus.OK).body(jobService.getAllJobsRequest());
	}

	// 9. Post job by HR
	@GetMapping("postjob/{jobId}")
	public ResponseEntity<ResponseDto> postJobRequest(@PathVariable String jobId) {

		boolean isPosted = jobService.postJobs(jobId);

		if (isPosted)
			return ResponseEntity.status(HttpStatus.CREATED)
					.body(new ResponseDto(JobConstant.Status_201, JobConstant.status_201_message));

		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new ResponseDto(JobConstant.status_404, JobConstant.status_404_message));
	}

	// 10 . get shortlisted candidate by ID
	@GetMapping("shortlist/{candidateId}")
	public ResponseEntity<ResponseDto> ShortlistJob(@PathVariable String candidateId) {
		candidateService.shortlistCandidate(candidateId);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ResponseDto(CandidateConstant.status_201, CandidateConstant.status_201_message_shortlist));
	}

	// 11. get Candidate Assessment
	@GetMapping("assessment/{candidateId}")
	public ResponseEntity<AssessmentResponseDto> getCandidateAssessment(@PathVariable String candidateId) {

		return ResponseEntity.status(HttpStatus.OK).body(hrService.getAssessment(candidateId));
	}

	// 12 . Add candidate to Employee
	@PostMapping("candidatetoemployee/{jobId}/{candidateId}")
	public ResponseEntity<ResponseDto> addCandidateToEmployee(@RequestBody EmployeeDto employeeDto,
			@PathVariable String jobId , @PathVariable String candidateId) {
		String isAdded = hrService.addCandidateAsEmplloyee(employeeDto, jobId);
		System.out.println(isAdded);
		if(isAdded != null) {
			boolean isUpdated = candidateService.updateCandidate(candidateId);
			
			if(isUpdated) {
				return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(CandidateConstant.status_201,
						CandidateConstant.status_201_message_candidate_to_employee));
			}
		}
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseDto(CandidateConstant.status_400 , CandidateConstant.status_400_FailToAddCandidateAsEmployee));	
	}

	// 13. get available interviewer
	@GetMapping("allinterviewer")
	public ResponseEntity<List<EmployeeDto>> getInterviewer() {

		return ResponseEntity.status(HttpStatus.OK).body(hrService.getInterviewer());
	}

	// 14 . add interview
	@PostMapping("scheduleinterview")
	public ResponseEntity<ResponseDto> addInterview(@RequestBody InterviewerDto interviewerDto) {
		hrService.scheduleInterview(interviewerDto);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ResponseDto(ResponseConstants.STATUS_201, ResponseConstants.STATUS_201_INTERVIEW));
	}

	// 15 . Download selected candidate report
	@GetMapping("selectedcandidate/export")
	public ResponseEntity<ResponseDto> downloadReport() {
		boolean report = hrService.generateReport();

		if (report) {
			return ResponseEntity.status(HttpStatus.OK)
					.body(new ResponseDto(ResponseConstants.STATUS_200, ResponseConstants.REPORT));
		}

		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new ResponseDto(ResponseConstants.STATUS_400, ResponseConstants.REPORT_FAILED));
	}
}
