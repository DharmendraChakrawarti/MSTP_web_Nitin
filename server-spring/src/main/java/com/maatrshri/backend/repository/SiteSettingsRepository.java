package com.maatrshri.backend.repository;

import com.maatrshri.backend.entity.SiteSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SiteSettingsRepository extends JpaRepository<SiteSettings, Long> {

    /** SiteSettings is a singleton — always fetch the first (only) row */
    default Optional<SiteSettings> findSingleton() {
        return findAll().stream().findFirst();
    }
}
