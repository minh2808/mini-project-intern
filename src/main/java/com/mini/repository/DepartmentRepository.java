package com.mini.repository;

import com.mini.entity.DepartmentsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface DepartmentRepository  extends JpaRepository<DepartmentsEntity, Long> , JpaSpecificationExecutor<DepartmentsEntity> {
    Optional<DepartmentsEntity> findById(Long id);
}
