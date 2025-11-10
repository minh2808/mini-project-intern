package com.mini.service;

import com.mini.entity.LookupValuesEntity;

public interface LookupValuesService {
    public LookupValuesEntity getLookupValuesEntityByGroupAndCd ( String group , Integer cd );
    public LookupValuesEntity getLookupValuesEntityByGroupAndValue ( String group , String value );
}
