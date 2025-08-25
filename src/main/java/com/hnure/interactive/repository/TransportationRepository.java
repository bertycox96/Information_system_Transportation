package com.hnure.interactive.repository;

import com.hnure.interactive.models.Transportation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransportationRepository extends JpaRepository<Transportation, Long> {
    List<Transportation> findAllByClientId(Long id);
}

