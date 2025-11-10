package com.mini.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Builder
@Data
public class UserRequestDto {

    private String id ;

    @NotBlank ( message = "userName không được để trống")
    private String userName;
    private String fullName;

    @NotBlank ( message = "email không được để trống")
    @Email ( message = "email không đúng định dạng")
    private String email;

    private LocalDate birthDate;
    private String genderValue;
    private String address;
    private String phoneNo;
    private String faxNo;
    private String identity;
    private String identityTypeValue;
    private LocalDate identityIssuedDate;
    private String identityIssuedPlace;
    private Long departmentId;
    private String positionValue;
    private Integer statusFlg;
    private Long companyProfileId;
    private String description;
    private String lastUpdatedBy;
    private LocalDate lastUpdatedDate;
    private String createdBy;
    private LocalDate createdDate;
}
