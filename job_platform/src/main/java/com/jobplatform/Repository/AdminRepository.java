package com.jobplatform.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jobplatform.Entity.Admin;
import com.jobplatform.Enum.Role;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
    List<Admin> findByRole(Role role);
    
 // Find admin by email (through user)
    @Query("SELECT a FROM Admin a JOIN FETCH a.user u WHERE u.email = :email")
    Optional<Admin> findByUserEmail(@Param("email") String email);

}












