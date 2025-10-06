package com.jobplatform.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.jobplatform.DTO.RecruitorDTO;
import com.jobplatform.Entity.Recruiter;
import com.jobplatform.Entity.User;
import com.jobplatform.Repository.RecruitorRepository;
import com.jobplatform.Repository.UserRepository;

@Service
@Transactional
public class RecruitorService {

    @Autowired
    private RecruitorRepository recruitorRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ Save or Update Recruiter
    public Recruiter createOrUpdateRecruitor(RecruitorDTO dto) {
    	Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Logged-in user not found"));

        Recruiter recruiter = recruitorRepository.findByRecruitorEmail(dto.getRecruitorEmail())
                .orElse(new Recruiter());

        recruiter.setRecruitorName(dto.getRecruitorName());
        recruiter.setRecruitorEmail(dto.getRecruitorEmail());
        recruiter.setCompanyName(dto.getCompanyName());
        recruiter.setRecruitorPhone(dto.getRecruitorPhone());
        recruiter.setDesignation(dto.getDesignation());
        recruiter.setUser(user);

        return recruitorRepository.save(recruiter);
    }

    // ✅ Get Recruiter by Email (throw exception if not found)
    public Recruiter getRecruitorByEmail(String recruitorEmail) {
        return recruitorRepository.findByRecruitorEmail(recruitorEmail)
                .orElseThrow(() -> new RuntimeException("Recruiter not found with email: " + recruitorEmail));
    }
}
