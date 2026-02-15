package com.example.employeemanagement.Repository;



import com.example.employeemanagement.models.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {
         Optional<AppUser> findByUsername(String username);
}

