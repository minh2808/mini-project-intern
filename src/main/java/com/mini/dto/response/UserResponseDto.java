package com.mini.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Builder
@Data
public class UserResponseDto {

    private String id;
    private String userName;
    private String fullName;
    private String birthDate;
    private String email;
    private Integer statusFlag;
    private String departmentName;
    private String positionTitle;
    private String companyName;
    private String stockCode;
    private String stockExchange;
    private LocalDate createdDate;
    private String createdBy;
    private LocalDate lastUpdatedDate;
    private String lastUpdatedBy;
}
