package com.jobplatform.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.jobplatform.Entity.SubscriptionPlan;
import com.jobplatform.Enum.PlanName;

@Repository
public interface SubscriptionPlanRepository extends JpaRepository<SubscriptionPlan, Long> {
    SubscriptionPlan findByPlanName(PlanName planName);
}
