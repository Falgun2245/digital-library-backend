package com.libraryManagementApp.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@RequiredArgsConstructor
@Entity
@Table(name = "books_table")
public class BookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookId;

    @Column(name = "book_name" , nullable = false)
    private String bookName;

    @Column(name = "book_images")
    private String bookImages;

    @Column(name = "book_createTime" , nullable = false,updatable = false)
    @CreatedDate
    private LocalDateTime bookCreateTime;

    @Column(name = "book_price",nullable = false)
    private Double Price;

    @Column(name = "book_updateTime" , nullable = false)
    @LastModifiedDate
    private LocalDateTime bookUpdateTime;

    @JoinColumn(name = "userId") // foreign key
    @ManyToOne(fetch = FetchType.EAGER)
    private UserEntity user;

    @OneToMany(mappedBy = "book",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<BookIssueEntity> bookIssueEntityList = new ArrayList<>();

    @OneToMany(mappedBy = "book",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<TransectionEntity> transectionEntityList = new ArrayList<>();

    @JoinColumn(name = "author_id")
    @ManyToOne(fetch = FetchType.EAGER)
    private AuthorEntity author;

    @JoinColumn(name = "category_id")
    @ManyToOne(fetch = FetchType.EAGER)
    private CategoryEntity category;

    @OneToMany(mappedBy = "book",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<BookCopiesEntity> bookCopiesEntities = new ArrayList<>();
}