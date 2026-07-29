package com.maatrshri.backend.repository;

import com.maatrshri.backend.entity.ServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {

    List<ServiceEntity> findAllByOrderByCreatedAtDesc();

    Optional<ServiceEntity> findByServiceId(String serviceId);

    boolean existsByServiceId(String serviceId);
}
