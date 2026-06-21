package com.mindgate.main.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mindgate.main.constant.EmployeeResponseConstant;
import com.mindgate.main.domain.Project;
import com.mindgate.main.dto.AddEmployeeToProjectDto;
import com.mindgate.main.dto.EmployeeDto;
import com.mindgate.main.dto.InsertUpdateDto;
import com.mindgate.main.dto.JobDto;
import com.mindgate.main.dto.JobForPmDto;
import com.mindgate.main.dto.ProjectDto;
import com.mindgate.main.dto.ProjectUpdateDto;
import com.mindgate.main.repository.JobRepository;
import com.mindgate.main.repository.ProjectRepository;
import com.mindgate.main.repository.impl.ProjectRepositoryImpl;
import com.mindgate.main.service.JobService;
import com.mindgate.main.service.ProjectManagerService;

import ch.qos.logback.core.status.Status;

@RestController
@RequestMapping("projectmanager")
@CrossOrigin("http://localhost:4200")
public class ProjectManagerController {
	
	ProjectManagerService projectManagerService;

	public ProjectManagerController( ProjectManagerService projectManagerService) {
		this.projectManagerService = projectManagerService;
	}

	@GetMapping("pendingjobs/{pmId}")
	public ResponseEntity<List<JobForPmDto>> getPendingJobs(@PathVariable String pmId){
		return ResponseEntity.status(HttpStatus.OK).body(projectManagerService.getPendingJobs(pmId));
	}
	
	@GetMapping("terminatedjobs/{pmId}")
	public ResponseEntity<List<JobForPmDto>> getTerminatedJobs(@PathVariable String pmId){
		return ResponseEntity.status(HttpStatus.OK).body(projectManagerService.getTerminatedJobs(pmId));
	}
	
	@GetMapping("forwardedjobs/{pmId}")
	public ResponseEntity<List<JobForPmDto>> getForwarededJobs(@PathVariable String pmId){
		return ResponseEntity.status(HttpStatus.OK).body(projectManagerService.getForwardedJobs(pmId));
	}
	
	@GetMapping("getprojectsforpm/{pmId}")
	public ResponseEntity<ProjectDto> getAllProjectsForPm(@PathVariable String pmId){
		return ResponseEntity.status(HttpStatus.OK).body(projectManagerService.getAllProjectsForPm(pmId));
	}

	@GetMapping("workbenchbyskill/{jobId}")
	public ResponseEntity<List<EmployeeDto>> getWorkbenchEmployeesBySkills(@PathVariable String jobId){
		return ResponseEntity.status(HttpStatus.OK).body(projectManagerService.getWorkbenchEmployeesBySkills(jobId));	
	}
	
	@PostMapping("postemp")
    public ResponseEntity<InsertUpdateDto>  addEmployeeToProject(@RequestBody AddEmployeeToProjectDto addEmployeeToProjectDto) {
        if(projectManagerService.addEmployeeToProject(addEmployeeToProjectDto)) {
            return ResponseEntity.status(HttpStatus.CREATED).body(new InsertUpdateDto(EmployeeResponseConstant.status_201, EmployeeResponseConstant.status_201_message) );
        }
        return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(new InsertUpdateDto(EmployeeResponseConstant.status_400, EmployeeResponseConstant.status_400_message));
    }
	
	@GetMapping("forwardtohr/{jobId}")
	public boolean updateForwardToHr(@PathVariable String jobId) {
		return projectManagerService.forwardToHr(jobId);
	}
	
	
	@GetMapping("getjob/{jobId}")
    public ResponseEntity<JobDto> getJobByJobId(@PathVariable String jobId){
        return ResponseEntity.status(HttpStatus.OK).body(projectManagerService.getJobForPmByJobId(jobId));
    }

	
}
