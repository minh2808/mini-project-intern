package com.mini.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table ( name ="COMPANY_PROFILES")
@Getter
@Setter
public class CompanyProfilesEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;

    @Column(length = 255 , nullable = false)
    private String companyName;

    @Column(length = 10 , nullable = false)
    private String stockCode ;

    @Column(length = 10 , nullable = false)
    private String stockExchange ;


}
