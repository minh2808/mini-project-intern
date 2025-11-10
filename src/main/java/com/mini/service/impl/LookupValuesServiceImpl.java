package com.mini.service.impl;

import com.mini.entity.LookupValuesEntity;
import com.mini.repository.LookupValuesRepository;
import com.mini.service.LookupValuesService;
import com.mini.specifications.LookupValuesSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.lang.invoke.MethodHandles;

@Service
public class LookupValuesServiceImpl implements LookupValuesService {

    @Autowired
    private LookupValuesRepository lookupValuesRepository;

    @Override
    public LookupValuesEntity getLookupValuesEntityByGroupAndCd( String group , Integer cd ) {
        Specification<LookupValuesEntity> spec = ((root, query, criteriaBuilder)-> criteriaBuilder.conjunction()) ;
        if ( group != null ) {
            spec = spec.and(LookupValuesSpecification.getLookupByGroup(group));
        }
        if ( cd != null ) {
            spec = spec.and(LookupValuesSpecification.getLookupByCd(cd)) ;
        }
        return lookupValuesRepository.findOne(spec).orElseThrow(null) ;
    }

    @Override
    public LookupValuesEntity getLookupValuesEntityByGroupAndValue(String group, String value) {
        Specification<LookupValuesEntity> spec = ((root, query, criteriaBuilder)-> criteriaBuilder.conjunction()) ;

        if ( group != null ) {
            spec = spec.and(LookupValuesSpecification.getLookupByGroup(group));
        }
        if ( value != null ) {
            spec = spec.and(LookupValuesSpecification.getLookupByValue(value));
        }
        return lookupValuesRepository.findOne(spec).orElseThrow(null) ;
    }


}
