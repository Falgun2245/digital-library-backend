package com.libraryManagementApp.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@RequiredArgsConstructor
@Entity
@Table(name = "CategoryTable")
public class CategoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long CategoryId;

    @Column(name = "CategoryName",nullable = false,unique = true)
    private String categoryName;

    @Column(name = "createTime",nullable = false,updatable = false)
    private LocalDateTime categoryCreateTime;

    @Column(name = "updateTime",nullable = false)
    private LocalDateTime categoryUpdateTime;

    @OneToMany(mappedBy = "category",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<BookEntity> bookEntityList = new ArrayList<>();

    @OneToMany(mappedBy = "category",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<AuthorEntity> authorEntityList = new ArrayList<>();
}