package com.mini.repository;

import com.mini.entity.LookupValuesEntity;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface LookupValuesRepository extends JpaRepository<LookupValuesEntity , String> , JpaSpecificationExecutor<LookupValuesEntity> {


    Optional<LookupValuesEntity> findOne(Specification<LookupValuesEntity> specification);
}
