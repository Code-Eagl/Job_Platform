package com.jobplatform.Entity;


import java.util.ArrayList;
import java.util.List;

import com.jobplatform.Enum.PlanName;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "plans")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubscriptionPlan {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	@Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    public PlanName planName;  // enum
    // Recruiter limits
    private int maxJob;
    private int maxProfile;

    // Employee limits
    private int maxApplications;
    private int maxJobViews;

    private int validity;  // in days
    private double price;

    // Mapping
    @OneToMany(mappedBy = "plan", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PaidSubscription> subscriptions = new ArrayList<>();
}
