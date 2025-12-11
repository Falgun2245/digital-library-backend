package com.libraryManagementApp.repository;

import com.libraryManagementApp.entity.BookCopiesEntity;
import com.libraryManagementApp.enums.CopyStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CopiesRepository extends JpaRepository<BookCopiesEntity,Long> {

    Integer countByBookBookNameContaining(String bookName);
    List<BookCopiesEntity> findByCopyStatusContaining(String copyStatus);
}