package com.mini.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table ( name = "USERS")
@Getter
@Setter
public class UserEntity extends BaseEntity {

    @Id
    @Column(name = "ID", updatable = false, nullable = false)
    private String id;

    @PrePersist
    public void prePersist() {
        if (id == null) {
            id = UUID.randomUUID().toString();  // tự sinh UUID trước khi insert
        }
    }

    @Column( length = 30, nullable = false)
    private String userName;

    @Column(length = 18, nullable = false)
    private String password = "123456";

    @Column( length = 50, nullable = false)
    private String fullName;

    @Column()
    private LocalDate birthDate;

    @Column()
    private Integer genderCd;

    @Column( length = 255)
    private String address;

    @Column( length = 20)
    private String phoneNo;

    @Column( length = 20)
    private String faxNo;

    @Column(  length = 50, nullable = false)
    private String email;

    @Column( length = 20)
    private String identity;

    @Column()
    private Integer identityTypeCd;

    @Column()
    private LocalDate identityIssuedDate;

    @Column( length = 20)
    private String identityIssuedPlace;

    @Column( nullable = false)
    private Integer positionCd;

    @Column( nullable = false)
    private Integer statusFlg = 1;

    @Column( length = 255)
    private String description;

    @ManyToOne ( fetch = FetchType.LAZY)
    @JoinColumn( name = "DEPARTMENT_ID" , nullable = false)
    private DepartmentsEntity department;

    @ManyToOne ( fetch = FetchType.LAZY)
    @JoinColumn ( name = "COMPANY_PROFILE_ID" , nullable = false )
    private CompanyProfilesEntity companyProfile;

    @OneToMany (mappedBy = "user" , fetch = FetchType.LAZY)
    private List<UserHistoryEntity> listUserHistory ;




}
