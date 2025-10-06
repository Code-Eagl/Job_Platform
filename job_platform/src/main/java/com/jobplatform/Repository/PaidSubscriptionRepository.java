package com.jobplatform.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobplatform.Entity.Employee;
import com.jobplatform.Entity.PaidSubscription;
import com.jobplatform.Enum.PaymentStatus;

@Repository
public interface PaidSubscriptionRepository extends JpaRepository<PaidSubscription, Long> {

    // Employee-based queries using denormalized email column
    List<PaidSubscription> findByEmployeeEmail(String employeeEmail);
    List<PaidSubscription> findByEmployee_Id(Long employeeId);

    // Recruiter-based queries using denormalized email column
    List<PaidSubscription> findByRecruiterEmail(String recruiterEmail);
    List<PaidSubscription> findByRecruiter_Id(Long recruiterId);

    // Employee or Recruiter combined queries
    List<PaidSubscription> findByEmployeeEmailOrRecruiterEmail(String employeeEmail, String recruiterEmail);
    List<PaidSubscription> findByEmployee_IdOrRecruiter_Id(Long employeeId, Long recruiterId);

    // By PaymentStatus
    List<PaidSubscription> findByPaymentStatus(PaymentStatus status);

   //By start and end date
    List<PaidSubscription> findByStartDate(LocalDate startDate);
    List<PaidSubscription> findByEndDate(LocalDate endDate);

}
