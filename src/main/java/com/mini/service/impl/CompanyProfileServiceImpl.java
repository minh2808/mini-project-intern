package com.mini.service.impl;

import com.mini.entity.CompanyProfilesEntity;
import com.mini.exception.IdInvalidExceptionHandler;
import com.mini.repository.CompanyProfileRepository;
import com.mini.service.CompanyProfileService;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CompanyProfileServiceImpl implements CompanyProfileService {

    @Autowired
    private CompanyProfileRepository companyProfileRepository;

    @Override
    public CompanyProfilesEntity getById(Long id) {

        return companyProfileRepository.findById(id).orElseThrow(
                () -> new IdInvalidExceptionHandler("Không tìm thấy company profiles náo có id là " + String.valueOf(id) )
        );
    }
}
