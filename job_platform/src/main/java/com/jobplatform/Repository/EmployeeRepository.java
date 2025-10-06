package com.jobplatform.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jobplatform.Entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);

    // Optimized method for PaidSubscription login
    @Query("SELECT e FROM Employee e JOIN FETCH e.user u WHERE u.email = :email")
    Optional<Employee> findByUserEmail(@Param("email") String email);
}
