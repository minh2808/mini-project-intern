package com.mini.specifications;


import com.mini.entity.UserEntity;
import org.springframework.data.jpa.domain.Specification;

public class UserSpecification {
    public static Specification<UserEntity> getUserByName ( String name ) {
        return ( (root, query, criteriaBuilder) ->
                criteriaBuilder.like(criteriaBuilder.lower(root.get("fullName")), name.toLowerCase()) );
    }

}
