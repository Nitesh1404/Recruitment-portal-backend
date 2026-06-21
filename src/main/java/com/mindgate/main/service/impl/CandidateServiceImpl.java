package com.mindgate.main.service.impl;

import java.util.List;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import com.mindgate.main.domain.Candidate;
import com.mindgate.main.domain.Job;
import com.mindgate.main.dto.CandidateDto;
import com.mindgate.main.dto.JobDto;
import com.mindgate.main.repository.CandidateRepository;
import com.mindgate.main.repository.JobRepository;
import com.mindgate.main.repository.mapper.CandidateMapper;
import com.mindgate.main.repository.mapper.JobMapper;
import com.mindgate.main.service.CandidateService;

@Service
public class CandidateServiceImpl implements CandidateService {

	CandidateRepository candidateRepository;
	JobRepository jobRepository;

	public CandidateServiceImpl(CandidateRepository candidateRepository, JobRepository jobRepository) {
		super();
		this.candidateRepository = candidateRepository;
		this.jobRepository = jobRepository;
	}

	@Override
	public List<CandidateDto> filterCandidate(String jobId) {
		JobDto jobDto = jobRepository.getJobById(jobId);
		Job jobDomain = JobMapper.mapToJonDescription(jobDto, new Job());

		return candidateRepository.filterCandidate(jobDomain);
	}

	@Override
	public boolean addCandidate(Candidate candidateDomain) {
		return candidateRepository.addCandidate(candidateDomain);
	}

	@Override
	public boolean sendSelectionMail(String candidateId) {

		return candidateRepository.updateIsSelectionMailSent(candidateId);

	}

	@Override
	public boolean sendInvitationMail(String candidateId) {

		return candidateRepository.updateIsInvitationMailSent(candidateId);
	}

	@Override
	public List<CandidateDto> getAllSelectedCandidate() {
		// TODO Auto-generated method stub
		return candidateRepository.getAllSelectedCandidate();
	}

	@Override
	public List<CandidateDto> getAllCandidate() {
		// TODO Auto-generated method stub
		return candidateRepository.getAllCandidate();
	}

	@Override
	public CandidateDto getCandidateById(String candidateId) {
		// TODO Auto-generated method stub
		return candidateRepository.getCandidateById(candidateId);
	}

	@Override
	public boolean shortlistCandidate(String candidateId) {
		CandidateDto candidateDto = candidateRepository.getCandidateById(candidateId);
		Candidate candidateDomain = CandidateMapper.mapToCandidate(candidateDto, new Candidate());

		return candidateRepository.updateIsShortlisted(candidateDomain);
	}
	
	@Override
	public boolean updateCandidate(String candidateId) {
		
		return candidateRepository.updateCandidate(candidateId);
	}

}
