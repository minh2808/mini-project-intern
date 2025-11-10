package com.mini.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table ( name = "DEPARTMENTS")
@Getter
@Setter
public class DepartmentsEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;

    @Column(length = 50)
    private String departmentName ;

    @Column(length = 255  )
    private String description ;

    @OneToMany ( mappedBy = "department" , fetch = FetchType.LAZY )
    private List<UserEntity> users ;
}
