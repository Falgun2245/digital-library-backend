package com.libraryManagementApp.entity;

import com.libraryManagementApp.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Data
@Entity
@Table(name = "transactions")
public class TransectionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "transectionAmount" , nullable = false,updatable = false)
    private Long transectionAmount;

    @Column(name = "createTime" , nullable = false,updatable = false)
    @CreatedDate
    private LocalDateTime transectionCreateTime;

    @Column(name = "updateTime",nullable = false)
    @LastModifiedDate
    private LocalDateTime transectionUpdateTime;

    @Column(name = "orderId",nullable = false,unique = true)
    private String razorpayOrderId;

    @Column(name = "paymentId",nullable = false,unique = true)
    private String razorpayPaymentId;

    @Column(name = "signature",nullable = false,unique = true)
    private String razorpaySignature;

    @Column(name = "paymentMethod",nullable = false)
    private String paymentMethod;

    @Column(name = "paymentStatus",nullable = false)
    @Enumerated(value = EnumType.STRING)
    private PaymentStatus status;

    @Column(name = "currency",nullable = false)
    private String currency;

    @JoinColumn(name = "user_id")
    @ManyToOne(fetch = FetchType.EAGER)
    private UserEntity user;

    @JoinColumn(name = "book_id")
    @ManyToOne(fetch = FetchType.EAGER)
    private BookEntity book;
}