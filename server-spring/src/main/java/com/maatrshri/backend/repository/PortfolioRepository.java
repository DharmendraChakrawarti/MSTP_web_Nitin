package com.maatrshri.backend.repository;

import com.maatrshri.backend.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {

    List<Portfolio> findAllByOrderByCreatedAtDesc();

    Optional<Portfolio> findByPortfolioId(String portfolioId);

    boolean existsByPortfolioId(String portfolioId);
}
