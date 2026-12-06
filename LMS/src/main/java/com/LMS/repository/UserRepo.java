package com.LMS.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.LMS.entity.User;

public interface UserRepo extends JpaRepository<User,UUID> {
	boolean existsByEmail(String email);
	boolean existsByMobile(long mobile);
	Optional<User> findByEmail(String email);
	boolean existsByToken(String token);
	Optional<User> findByToken(String token);
   
}
