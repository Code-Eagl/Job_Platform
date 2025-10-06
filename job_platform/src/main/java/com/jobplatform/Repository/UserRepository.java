package com.jobplatform.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jobplatform.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
    // Return Optional to allow use of orElseThrow()
    Optional<User> findByEmail(String email);
    //Optional<User> findById(String userId);

}
