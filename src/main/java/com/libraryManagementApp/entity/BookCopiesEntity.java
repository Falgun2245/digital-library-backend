package com.libraryManagementApp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Entity
@Table(name = "bookCopiesTable")
public class BookCopiesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long copiesId;

    @Value("${status}")
    @Column(name = "copyStatus",nullable = false)
    private String copyStatus;

    @Column(name = "barCode",nullable = false,unique = true)
    private String barCode;

    @DateTimeFormat
    @Column(name = "copiesCreateTime",nullable = false,updatable = false)
    private LocalDateTime copiesCreateTime;

    @LastModifiedDate
    @Column(name = "copiesUpdateTime",nullable = false)
    private LocalDateTime copiesUpdateTime;

    @JoinColumn(name = "book_id")
    @ManyToOne(fetch = FetchType.EAGER)
    private BookEntity book;
}