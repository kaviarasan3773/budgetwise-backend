package com.kaviarasan.budgetwise.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kaviarasan.budgetwise.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{

	Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
    
    Optional<User> findByResetToken(String resetToken);
}
