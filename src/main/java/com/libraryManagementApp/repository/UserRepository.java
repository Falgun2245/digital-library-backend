package com.libraryManagementApp.repository;

import com.libraryManagementApp.entity.UserEntity;
import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity , Long> {

    Optional<UserEntity> findByUserPhoneNo(String userPhoneNo);

    Optional<UserEntity> findByUserEmailId(String userEmailId);

    UserEntity findByUserNameContaining(String userName);
}