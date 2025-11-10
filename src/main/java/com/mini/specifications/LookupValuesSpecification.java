package com.mini.specifications;

import com.mini.constant.LookupValuesGroup;
import com.mini.entity.LookupValuesEntity;
import org.springframework.boot.autoconfigure.rsocket.RSocketProperties;
import org.springframework.data.jpa.domain.Specification;

public class LookupValuesSpecification {

    public static Specification<LookupValuesEntity> getLookupByGroup (String group) {
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("lookupGroup"), LookupValuesGroup.valueOf(group.toUpperCase())));
    }

    public static Specification<LookupValuesEntity> getLookupByCd (Integer cd) {
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("lookupCd"), cd));
    }

    public static Specification<LookupValuesEntity> getLookupByValue (String value) {
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.equal(criteriaBuilder.upper(root.get("lookupValue")), value.toUpperCase()));
    }
}
