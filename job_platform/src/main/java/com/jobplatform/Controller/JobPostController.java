package com.jobplatform.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jobplatform.DTO.JobPostDTO;
import com.jobplatform.DTO.JobPostResponseDTO;
import com.jobplatform.Enum.JobType;
import com.jobplatform.Service.JobPostService;

@RestController
@RequestMapping("/api/jobposts")
public class JobPostController {

    @Autowired
    private JobPostService jobPostService;

    @PostMapping("/createjob")
    public ResponseEntity<JobPostResponseDTO> createJob(@RequestBody JobPostDTO dto) {
        return ResponseEntity.ok(jobPostService.createJob(dto));
    }

    @GetMapping("/alljobs")
    public ResponseEntity<List<JobPostResponseDTO>> getAllJobs() {
        return ResponseEntity.ok(jobPostService.getAllJobsDTO());
    }

    @GetMapping("/recruiters/{recruiterEmail}")
    public ResponseEntity<List<JobPostResponseDTO>> getJobByRecruiter(@PathVariable String recruiterEmail) {
        return ResponseEntity.ok(jobPostService.getJobByRecruiterDTO(recruiterEmail));
    }

    @GetMapping("/search/company/{companyName}")
    public ResponseEntity<List<JobPostResponseDTO>> getJobByCompanyName(@PathVariable String companyName) {
        return ResponseEntity.ok(jobPostService.searchJobByCompanyName(companyName));
    }

    @GetMapping("/search/title/{jobTitle}")
    public ResponseEntity<List<JobPostResponseDTO>> getJobByJobTitle(@PathVariable String jobTitle) {
        return ResponseEntity.ok(jobPostService.searchJobByJobTitle(jobTitle));
    }

    @GetMapping("/search/location/{jobLocation}")
    public ResponseEntity<List<JobPostResponseDTO>> getJobByJobLocation(@PathVariable String jobLocation) {
        return ResponseEntity.ok(jobPostService.searchJobByJobLocation(jobLocation));
    }

    @GetMapping("/search/type/{jobType}")
    public ResponseEntity<List<JobPostResponseDTO>> getJobByJobType(@PathVariable JobType jobType) {
        return ResponseEntity.ok(jobPostService.searchJobByJobType(jobType));
    }
}
