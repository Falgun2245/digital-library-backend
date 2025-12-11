package com.libraryManagementApp.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@RequiredArgsConstructor
@Entity
@Table(name = "user_Table")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(name = "user_name" , nullable = false)
    private String userName;

    @Email
    @Column(name = "user_email" , nullable = false , unique = true)
    private String userEmailId;

    @Column(name = "user_password" , nullable = false , unique = true)
    private String userPassword;

    @Column(name = "user_address" , nullable = false)
    private String userAddress;

    @Column(name = "user_mobileNo" , nullable = false , unique = true)
    private String userPhoneNo;

    @Column(name = "user_image")
    private String userImage;

    @CreatedDate
    @Column(name = "userCreateTime" , nullable = false,updatable = false)
    private LocalDateTime userCreateTime;

    @LastModifiedDate
    @Column(name = "userUpdateTime" , nullable = false)
    private LocalDateTime userUpdateTime;

    @OneToMany(mappedBy = "user",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<BookEntity> bookEntity = new ArrayList<>();

    @OneToMany(mappedBy = "user",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<BookIssueEntity> bookIssueEntities = new ArrayList<>();

    @OneToMany(mappedBy = "user",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<TransectionEntity> transectionEntities = new ArrayList<>();
}