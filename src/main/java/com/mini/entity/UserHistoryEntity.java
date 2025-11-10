package com.mini.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "USER_HISTORY")
@Getter
@Setter
public class UserHistoryEntity {

    @Id
    @Column(name = "ID", updatable = false, nullable = false)
    private String id;

    public UserHistoryEntity() {
        this.id = UUID.randomUUID().toString();
    }

    @Column(  length = 20, nullable = false)
    private String fieldName;

    @Column( length = 255, nullable = false)
    private String oldValue;

    @Column(length = 255, nullable = false)
    private String newValue;

    @Column( length = 30, nullable = false)
    private String changedBy;


    @Column(nullable = false)
    private LocalDate changedDate;

    @ManyToOne ( fetch = FetchType.LAZY)
    @JoinColumn (name ="USER_ID" , nullable = false)
    private UserEntity user;
}