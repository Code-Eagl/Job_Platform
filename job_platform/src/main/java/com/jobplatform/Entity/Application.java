package com.jobplatform.Entity;



import java.time.LocalDate;

import com.jobplatform.Enum.ApplicationStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name="aplications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relations
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jobpost_id", nullable = false)
    private JobPost job;

    // Fields
    @Column(nullable = false)
    private String employeeEmail;

    @Column(nullable = false)
    private String recruiterEmail;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private String resumeUrl;
    
 // New field
    @Column(nullable = false)
    private LocalDate applicationDate;
}







