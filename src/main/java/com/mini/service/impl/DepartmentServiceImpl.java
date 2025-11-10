package com.mini.service.impl;

import com.mini.entity.DepartmentsEntity;
import com.mini.exception.IdInvalidExceptionHandler;
import com.mini.repository.DepartmentRepository;
import com.mini.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public DepartmentsEntity getById(Long id) {
        return departmentRepository.findById(id).orElseThrow(
                () ->   new IdInvalidExceptionHandler("Không tìm thấy department có id là " + String.valueOf(id))
        );
    }
}
