package com.maatrshri.backend.repository;

import com.maatrshri.backend.entity.Career;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CareerRepository extends JpaRepository<Career, Long> {

    List<Career> findAllByOrderByCreatedAtDesc();

    Optional<Career> findByJobId(String jobId);
}
