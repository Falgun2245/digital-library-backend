package com.libraryManagementApp.repository;

import com.libraryManagementApp.entity.BookEntity;
import com.libraryManagementApp.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<BookEntity , Long> {

     List<BookEntity> findByUserUserEmailId(String userEmailId);

     List<BookEntity> findByUser(UserEntity user);

     List<BookEntity> findByBookNameContainingIgnoreCase(String bookName);

     List<BookEntity> findByBookName(String bookName);

     List<BookEntity> findByAuthorAuthorName(String authorName);

     List<BookEntity> findByCategoryCategoryNameContaining(String categoryName);

     List<BookEntity> findByAuthorAuthorNameContaining(String authorName);

     Integer countByAuthorAuthorNameContaining(String authorName);
}