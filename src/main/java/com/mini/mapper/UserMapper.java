package com.mini.mapper;

import com.mini.constant.LookupValuesGroup;
import com.mini.dto.request.UserRequestDto;
import com.mini.dto.response.UserResponseDto;
import com.mini.entity.CompanyProfilesEntity;
import com.mini.entity.DepartmentsEntity;
import com.mini.entity.LookupValuesEntity;
import com.mini.entity.UserEntity;
import com.mini.repository.UserRepository;
import com.mini.service.CompanyProfileService;
import com.mini.service.DepartmentService;
import com.mini.service.LookupValuesService;
import com.mini.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class UserMapper {
    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private CompanyProfileService companyProfilesService ;

    @Autowired
    private LookupValuesService lookupValuesService;

    public UserResponseDto toUserResponseDto(UserEntity userEntity) {

        CompanyProfilesEntity companyProfilesEntity = userEntity.getCompanyProfile();
        DepartmentsEntity departmentsEntity = userEntity.getDepartment();

        LookupValuesEntity lookupValuesEntity = lookupValuesService.getLookupValuesEntityByGroupAndCd(String.valueOf(LookupValuesGroup.POSITION) , userEntity.getPositionCd());

        return UserResponseDto.builder()
                .id(userEntity.getId())
                .userName(userEntity.getUserName())
                .fullName(userEntity.getFullName())
                .birthDate(String.valueOf(userEntity.getBirthDate()))
                .email(userEntity.getEmail())
                .statusFlag(userEntity.getStatusFlg())
                .departmentName(userEntity.getDepartment().getDepartmentName())
                .positionTitle(lookupValuesEntity.getLookupValue())
                .companyName(companyProfilesEntity.getCompanyName())
                .stockCode(companyProfilesEntity.getStockCode())
                .stockExchange(companyProfilesEntity.getStockExchange())
                .createdDate(userEntity.getCreatedDate())
                .createdBy(userEntity.getCreatedBy())
                .lastUpdatedBy(userEntity.getLastUpdatedBy())
                .lastUpdatedDate(userEntity.getLastUpdatedDate())
                .build();
    }

    public UserEntity toUserEntity(UserRequestDto requestDto) {
        UserEntity userEntity = new UserEntity();

        if (requestDto.getId() != null) {
            userEntity.setId(requestDto.getId());
        }

        LookupValuesEntity lookupValuesPositionEntity = lookupValuesService.getLookupValuesEntityByGroupAndValue(String.valueOf(LookupValuesGroup.POSITION), requestDto.getPositionValue());
        LookupValuesEntity lookupValuesGenderEntity = lookupValuesService.getLookupValuesEntityByGroupAndValue(String.valueOf(LookupValuesGroup.GENDER), requestDto.getGenderValue());
        LookupValuesEntity lookupValuesIdentityTypeEntity = lookupValuesService.getLookupValuesEntityByGroupAndValue(String.valueOf(LookupValuesGroup.IDENTITY_TYPE) , requestDto.getIdentityTypeValue());


        userEntity.setUserName(requestDto.getUserName());
        userEntity.setFullName(requestDto.getFullName());
        userEntity.setEmail(requestDto.getEmail());
        userEntity.setBirthDate(requestDto.getBirthDate());
        userEntity.setGenderCd(lookupValuesGenderEntity.getLookupCd());
        userEntity.setAddress(requestDto.getAddress());
        userEntity.setPhoneNo(requestDto.getPhoneNo());
        userEntity.setFaxNo(requestDto.getFaxNo());
        userEntity.setIdentity(requestDto.getIdentity());
        userEntity.setIdentityTypeCd(lookupValuesIdentityTypeEntity.getLookupCd());
        userEntity.setIdentityIssuedDate(requestDto.getIdentityIssuedDate());
        userEntity.setIdentityIssuedPlace(requestDto.getIdentityIssuedPlace());
        userEntity.setPositionCd(lookupValuesPositionEntity.getLookupCd());
        userEntity.setStatusFlg(requestDto.getStatusFlg());
        userEntity.setDescription(requestDto.getDescription());
        userEntity.setCreatedBy(requestDto.getCreatedBy());
        userEntity.setCreatedDate(requestDto.getCreatedDate());
        userEntity.setLastUpdatedBy(requestDto.getLastUpdatedBy());
        userEntity.setLastUpdatedDate(requestDto.getLastUpdatedDate());

        // Gán entity liên quan từ service/repository
        if (requestDto.getDepartmentId() != null) {
            DepartmentsEntity department = departmentService.getById(requestDto.getDepartmentId());
            userEntity.setDepartment(department);
        }

        if (requestDto.getCompanyProfileId() != null) {
            CompanyProfilesEntity company = companyProfilesService.getById(requestDto.getCompanyProfileId());
            userEntity.setCompanyProfile(company);
        }

        return userEntity;
    }

}

