package com.mini.repository;

import com.mini.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface UserRepository extends JpaRepository<UserEntity, String> , JpaSpecificationExecutor<UserEntity> {

    boolean existsByEmail(String email);

    boolean existsByUserName(String userName);
    Page<UserEntity> findAll(Specification<UserEntity> specification, Pageable pageable);
}
