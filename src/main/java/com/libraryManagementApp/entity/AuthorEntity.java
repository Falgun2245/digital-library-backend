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
@Table(name = "authorTable")
public class AuthorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long authorId;

    @Column(name = "authorName",nullable = false)
    private String authorName;

    @Column(name = "authorImage")
    private String authorImage;

    @Column(name = "authorCreateTime",nullable = false,updatable = false)
    private LocalDateTime authorCreateTime;

    @Column(name = "authorUpdateTime",nullable = false)
    private LocalDateTime authorUpdateTime;

    @OneToMany(mappedBy = "author",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<BookEntity> bookEntity = new ArrayList<>();

    @JoinColumn(name = "category_id")
    @ManyToOne(fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    private CategoryEntity category;
}