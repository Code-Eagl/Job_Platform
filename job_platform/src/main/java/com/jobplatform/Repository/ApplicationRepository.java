package com.jobplatform.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jobplatform.Entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    Optional<Application> findByJob_IdAndEmployee_Id(Long jobId, Long employeeId);

    List<Application> findByEmployee_Id(Long employeeId);

    List<Application> findByJob_Recruiter_Id(Long recruiterId);
}
