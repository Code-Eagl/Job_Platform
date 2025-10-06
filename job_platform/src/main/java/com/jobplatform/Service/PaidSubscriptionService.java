package com.jobplatform.Service;

import java.io.ByteArrayInputStream;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobplatform.DTO.PaidSubscriptionDTO;
import com.jobplatform.Entity.Employee;
import com.jobplatform.Entity.PaidSubscription;
import com.jobplatform.Entity.Recruiter;
import com.jobplatform.Entity.SubscriptionPlan;
import com.jobplatform.Enum.PaymentStatus;
import com.jobplatform.Repository.EmployeeRepository;
import com.jobplatform.Repository.PaidSubscriptionRepository;
import com.jobplatform.Repository.RecruitorRepository;
import com.jobplatform.Repository.SubscriptionPlanRepository;
import com.jobplatform.Security.InvoiceGenerator;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class PaidSubscriptionService {

    private final PaidSubscriptionRepository paidSubscriptionRepository;
    private final EmployeeRepository employeeRepository;
    private final RecruitorRepository recruitorRepository;
    private final SubscriptionPlanRepository planRepository;

    // ---------------- CREATE SUBSCRIPTION FOR LOGGED-IN USER ----------------
    public PaidSubscriptionDTO createSubscriptionSimple(Long planId, Long userId, String userType, Double amount) {
        SubscriptionPlan plan = planRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        PaidSubscription subscription = new PaidSubscription();
        subscription.setPlan(plan);
        subscription.setAmount(amount);
        subscription.setStartDate(LocalDate.now());
        subscription.setEndDate(LocalDate.now().plusDays(plan.getValidity()));
        subscription.setPaymentStatus(PaymentStatus.PENDING);

        if ("EMPLOYEE".equalsIgnoreCase(userType)) {
            Employee emp = employeeRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("Employee not found"));
            subscription.setEmployee(emp);
            subscription.setEmployeeEmail(emp.getEmail());
        } else if ("RECRUITER".equalsIgnoreCase(userType)) {
            Recruiter rec = recruitorRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("Recruiter not found"));
            subscription.setRecruiter(rec);
            subscription.setRecruiterEmail(rec.getRecruitorEmail());
        }

        PaidSubscription saved = paidSubscriptionRepository.save(subscription);
        return mapToDTO(saved);
    }

    // ---------------- GET SUBSCRIPTIONS BY PAYMENT STATUS ----------------
    public List<PaidSubscriptionDTO> getSubscriptionsByPaymentStatus(String status) {
        PaymentStatus ps;
        try {
            ps = PaymentStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid PaymentStatus. Allowed values: PAID, PENDING, FAILED");
        }

        return paidSubscriptionRepository.findByPaymentStatus(ps)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ---------------- GET BY EMPLOYEE OR RECRUITER ID ----------------
    public List<PaidSubscriptionDTO> getSubByEmployeeId(Long employeeId) {
        return paidSubscriptionRepository.findByEmployee_Id(employeeId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<PaidSubscriptionDTO> getSubByRecruiterId(Long recruiterId) {
        return paidSubscriptionRepository.findByRecruiter_Id(recruiterId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // ---------------- OTHER HELPERS ----------------
    private PaidSubscriptionDTO mapToDTO(PaidSubscription sub) {
        return PaidSubscriptionDTO.builder()
                .id(sub.getId())
                .amount(sub.getAmount())
                .userEmail(sub.getEmployee() != null ? sub.getEmployee().getEmail() :
                        sub.getRecruiter() != null ? sub.getRecruiter().getRecruitorEmail() : null)
                .startDate(sub.getStartDate())
                .endDate(sub.getEndDate())
                .paymentStatus(sub.getPaymentStatus())
                .invoiceUrl(sub.getInvoiceUrl())
                .build();
    }

    public ByteArrayInputStream generateInvoice(Long id) {
        PaidSubscription subscription = paidSubscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));
        return InvoiceGenerator.generateInvoice(subscription);
    }
}
