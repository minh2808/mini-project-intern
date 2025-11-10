package com.mini.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@MappedSuperclass
@Getter
@Setter
public abstract class BaseEntity {

    @Column (nullable = false , length = 30 )
    private String createdBy;

    @Column (nullable = false )
    private LocalDate createdDate;

    @Column (nullable = false , length = 30 )
    private String lastUpdatedBy;

    @Column (nullable = false )
    private LocalDate lastUpdatedDate;

}
