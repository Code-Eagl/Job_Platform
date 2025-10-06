package com.jobplatform.Service;

import com.jobplatform.Entity.SubscriptionPlan;
import com.jobplatform.Enum.PlanName;
import com.jobplatform.Repository.SubscriptionPlanRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriptionPlanService {

    @Autowired
    private SubscriptionPlanRepository planRepository;

    public List<SubscriptionPlan> getAllPlans() {
        return planRepository.findAll();
    }

    public SubscriptionPlan getPlanByName(PlanName planName) {
        return planRepository.findAll()
                .stream()
                .filter(plan -> plan.getPlanName() == planName)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Plan not found: " + planName));
    }

    public SubscriptionPlan createPlan(SubscriptionPlan plan) {
        return planRepository.save(plan);
    }

    // Auto-create default plans on application startup
    @PostConstruct
    public void initPlans() {
        if (planRepository.count() == 0) {
            planRepository.save(SubscriptionPlan.builder()
                    .planName(PlanName.BASIC)
                    .maxJob(5)
                    .maxProfile(10)
                    .maxApplications(20)
                    .maxJobViews(50)
                    .validity(30)
                    .price(499)
                    .build());

            planRepository.save(SubscriptionPlan.builder()
                    .planName(PlanName.STANDARD)
                    .maxJob(10)
                    .maxProfile(25)
                    .maxApplications(50)
                    .maxJobViews(100)
                    .validity(90)
                    .price(999)
                    .build());

            planRepository.save(SubscriptionPlan.builder()
                    .planName(PlanName.PREMIUM)
                    .maxJob(25)
                    .maxProfile(50)
                    .maxApplications(100)
                    .maxJobViews(200)
                    .validity(180)
                    .price(1999)
                    .build());

            planRepository.save(SubscriptionPlan.builder()
                    .planName(PlanName.ENTERPRISE)
                    .maxJob(100)
                    .maxProfile(500)
                    .maxApplications(1000)
                    .maxJobViews(2000)
                    .validity(365)
                    .price(9999)
                    .build());
        }
    }
}
