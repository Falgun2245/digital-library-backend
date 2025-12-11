package com.libraryManagementApp.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Data
@Entity
@Table(name = "bookIssueTable")
public class BookIssueEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "bookIssueName" , nullable = false)
    private String bookIssueName;

    @DateTimeFormat
    @CreatedDate
    @Column(name = "book_Issue_Date" , nullable = false,updatable = false)
    private LocalDateTime bookIssueDate;

    @DateTimeFormat
    @LastModifiedDate
    @Column(name = "book_Return_Date" , nullable = false)
    private LocalDateTime bookReturnDate;

    @JoinColumn(name = "userId") // foreign key column in Book Issue entity table.
    @ManyToOne(fetch = FetchType.EAGER)
    private UserEntity user;

    @JoinColumn(name = "bookId")
    @ManyToOne(fetch = FetchType.EAGER)
    private BookEntity book;
}