package com.jobplatform.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobplatform.DTO.JobPostDTO;
import com.jobplatform.DTO.JobPostResponseDTO;
import com.jobplatform.Entity.JobPost;
import com.jobplatform.Entity.Recruiter;
import com.jobplatform.Repository.JobPostRepository;
import com.jobplatform.Repository.RecruitorRepository;

@Service
@Transactional
public class JobPostService {

    @Autowired
    private JobPostRepository jobPostRepository;

    @Autowired
    private RecruitorRepository recruitorRepository;

    // Create a job and link with recruiter
    public JobPostResponseDTO createJob(JobPostDTO dto) {
        Recruiter recruiter = recruitorRepository.findByRecruitorEmail(dto.getRecruiterEmail())
                .orElseThrow(() -> new RuntimeException("Recruiter not found"));

        JobPost job = new JobPost();
        job.setJobTitle(dto.getJobTitle());
        job.setCompanyName(dto.getCompanyName());
        job.setJobLocation(dto.getJobLocation());
        job.setJobDescription(dto.getJobDescription());
        job.setJobType(dto.getJobType());
        job.setPostedDate(dto.getPostedDate());
        job.setDeadLineDate(dto.getDeadLineDate());
        job.setRecruiter(recruiter); // associate recruiter

        JobPost savedJob = jobPostRepository.save(job);
        return mapToDTO(savedJob);
    }

    // Helper method to map entity to DTO
    private JobPostResponseDTO mapToDTO(JobPost job) {
        return JobPostResponseDTO.builder()
                .id(job.getId())
                .jobTitle(job.getJobTitle())
                .companyName(job.getCompanyName())
                .jobLocation(job.getJobLocation())
                .jobDescription(job.getJobDescription())
                .recruiterName(job.getRecruiter().getRecruitorName())
                .recruiterEmail(job.getRecruiter().getRecruitorEmail())
                .jobType(job.getJobType())
                .postedDate(job.getPostedDate())
                .deadLineDate(job.getDeadLineDate())
                .build();
    }

    // Get all jobs
    public List<JobPostResponseDTO> getAllJobsDTO() {
        return jobPostRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Get jobs by recruiter email
    public List<JobPostResponseDTO> getJobByRecruiterDTO(String recruiterEmail) {
        return jobPostRepository.findByRecruiterEmail(recruiterEmail).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Search jobs by company
    public List<JobPostResponseDTO> searchJobByCompanyName(String companyName) {
        return jobPostRepository.findByCompanyName(companyName).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Search jobs by title
    public List<JobPostResponseDTO> searchJobByJobTitle(String jobTitle) {
        return jobPostRepository.findByJobTitle(jobTitle).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Search jobs by type
    public List<JobPostResponseDTO> searchJobByJobType(com.jobplatform.Enum.JobType jobType) {
        return jobPostRepository.findByJobType(jobType).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Search jobs by location
    public List<JobPostResponseDTO> searchJobByJobLocation(String jobLocation) {
        return jobPostRepository.findByJobLocationContainingIgnoreCase(jobLocation).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
}
