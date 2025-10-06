package com.jobplatform.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jobplatform.Entity.Recruiter;
import com.jobplatform.Entity.User;

@Repository
public interface RecruitorRepository extends JpaRepository<Recruiter, Long> {
    Optional<Recruiter> findByRecruitorEmail(String recruitorEmail);
    Optional<Recruiter> findByUser(User user);
    
    
    // Find recruiter by email (through user)
    @Query("SELECT r FROM Recruiter r JOIN FETCH r.user u WHERE u.email = :email")
    Optional<Recruiter> findByUserEmail(@Param("email") String email);
}








