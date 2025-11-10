package com.mini.entity;

import com.mini.constant.LookupValuesGroup;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "LOOKUP_VALUES")
@Getter
@Setter
public class LookupValuesEntity extends BaseEntity{

    @Id
    @Column(name = "ID", updatable = false, nullable = false)
    private String id;

    @PrePersist
    public void prePersist() {
        if (id == null) {
            id = UUID.randomUUID().toString();  // tự sinh UUID trước khi insert
        }
    }

    @Column(length = 255, nullable = false)
    private String lookupValue;

    @Column(nullable = false)
    private Integer lookupCd;

    @Column(length = 20, nullable = false)
    @Enumerated(EnumType.STRING)
    private LookupValuesGroup lookupGroup;

    @Column(nullable = false)
    private Integer statusFlg = 1; // Mặc định 1-active

    @Column(length = 255)
    private String description;

}
