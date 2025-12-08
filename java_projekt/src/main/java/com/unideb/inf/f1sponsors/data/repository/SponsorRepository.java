package com.unideb.inf.f1sponsors.data.repository;

import com.unideb.inf.f1sponsors.data.entity.SponsorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SponsorRepository extends JpaRepository<SponsorEntity, Long> {
    Optional<SponsorEntity> findByName(String name);
}
