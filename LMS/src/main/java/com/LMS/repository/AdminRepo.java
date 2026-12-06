package com.LMS.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.LMS.entity.Admin;

public interface AdminRepo extends JpaRepository<Admin,Integer> {
    boolean existsByEmail(String email);
    boolean existsByMobile(long mobile);
    boolean existsByToken(String token);
    Optional<Admin> findByEmail(String email);
    Optional<Admin> findByToken(String token);
    void deleteById(UUID id);
    Optional<Admin> findById(UUID id);
}
