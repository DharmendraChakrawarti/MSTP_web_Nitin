package com.maatrshri.backend.repository;

import com.maatrshri.backend.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {

    Optional<Admin> findByEmail(String email);

    Optional<Admin> findByEmailAndResetCodeAndResetCodeExpiresAfter(
            String email, String resetCode, LocalDateTime now);

    boolean existsByEmail(String email);
}
