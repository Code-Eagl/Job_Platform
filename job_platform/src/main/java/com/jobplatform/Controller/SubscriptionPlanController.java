package com.jobplatform.Controller;

import com.jobplatform.Entity.SubscriptionPlan;
import com.jobplatform.Enum.PlanName;
import com.jobplatform.Service.SubscriptionPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/plans")
public class SubscriptionPlanController {

    @Autowired
    private SubscriptionPlanService planService;

    // Get all available plans
    @GetMapping
    public List<SubscriptionPlan> getAllPlans() {
        return planService.getAllPlans();
    }

    // Get a specific plan by name (e.g., BASIC, STANDARD)
    @GetMapping("/{planName}")
    public SubscriptionPlan getPlanByName(@PathVariable PlanName planName) {
        return planService.getPlanByName(planName);
    }

    // Add a new custom plan manually
    @PostMapping("/add")
    public SubscriptionPlan createPlan(@RequestBody SubscriptionPlan plan) {
        return planService.createPlan(plan);
    }
}
