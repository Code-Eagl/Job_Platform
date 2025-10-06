package com.jobplatform.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobplatform.DTO.ApplicationDTO;
import com.jobplatform.DTO.ApplicationResponseDTO;
import com.jobplatform.Entity.Application;
import com.jobplatform.Entity.Employee;
import com.jobplatform.Entity.JobPost;
import com.jobplatform.Enum.ApplicationStatus;
import com.jobplatform.Repository.ApplicationRepository;
import com.jobplatform.Repository.EmployeeRepository;
import com.jobplatform.Repository.JobPostRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ApplicationService {

	  private final ApplicationRepository applicationRepository;
	    private final EmployeeRepository employeeRepository;
	    private final JobPostRepository jobPostRepository;

	    public ApplicationResponseDTO applyForJob(ApplicationDTO dto) {
	        if (dto.getJobId() == null || dto.getEmployeeEmail() == null) {
	            throw new IllegalArgumentException("Job ID and Employee Email cannot be null");
	        }

	        Employee employee = employeeRepository.findByEmail(dto.getEmployeeEmail())
	                .orElseThrow(() -> new RuntimeException("❌ Employee not found with email: " + dto.getEmployeeEmail()));

	        JobPost job = jobPostRepository.findById(dto.getJobId())
	                .orElseThrow(() -> new RuntimeException("❌ Job not found with id: " + dto.getJobId()));

	        Application application = Application.builder()
	                .employee(employee)
	                .job(job)
	                .employeeEmail(employee.getEmail())
	                .recruiterEmail(dto.getRecruiterEmail())
	                .resumeUrl(dto.getResumeUrl())
	                .status(ApplicationStatus.APPLIED)
	                .applicationDate(LocalDate.now())
	                .build();

	        applicationRepository.save(application);

	        return ApplicationResponseDTO.builder()
	                .applicationId(application.getId())
	                .employeeName(employee.getName())
	                .jobTitle(job.getJobTitle())
	                .status(application.getStatus())
	                .build();
	    }
	


    public List<Application> getApplicationsByEmployee(Long employeeId) {
        return applicationRepository.findByEmployee_Id(employeeId);
    }

    public List<Application> getApplicationsForRecruiter(Long recruiterId) {
        return applicationRepository.findByJob_Recruiter_Id(recruiterId);
    }

    public Application updateApplicationStatus(Long applicationId, ApplicationStatus status) {
        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        app.setStatus(status);
        return applicationRepository.save(app);
    }

    public String withdrawApplication(Long applicationId) {
        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        applicationRepository.delete(app);
        return "Application withdrawn successfully!";
    }
}
