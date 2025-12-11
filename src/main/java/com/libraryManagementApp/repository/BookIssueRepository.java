package com.libraryManagementApp.repository;

import com.libraryManagementApp.entity.BookIssueEntity;
import com.libraryManagementApp.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookIssueRepository extends JpaRepository<BookIssueEntity, Long> {

    List<BookIssueEntity> findByBookIssueNameContaining(String bookIssueName);

    List<BookIssueEntity> findByUserUserName(String userName);

    List<BookIssueEntity> findByUserUserId(Long userId);
}