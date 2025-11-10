package com.mini.repository;

import com.mini.entity.CompanyProfilesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CompanyProfileRepository extends JpaRepository<CompanyProfilesEntity, Long> {
     Optional<CompanyProfilesEntity> findById(Long id);
}
