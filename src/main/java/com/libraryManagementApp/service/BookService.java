package com.libraryManagementApp.service;

import com.libraryManagementApp.dto.BookDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface BookService {

    BookDto createBook(BookDto book , Long authorId,Long myId , String path , MultipartFile[] multipartFiles,Long categoryId) throws IOException;

    List<BookDto> getAllBooks();

    BookDto getBookById(Long myId);

    BookDto updateBookById(Long myId , BookDto bookDto);

    void deleteBookById(Long myId);

    List<BookDto> getAllBookByPages(int pageNo, int pageSize , String orderBy , String sortDir);

    List<BookDto> searchBookByTitle(String name);

    List<BookDto> getBookByUserEmail(String userEmailId);

    String getAvailableBooks(String bookName);

    List<BookDto> getAllBooksByAuthorName(String authorName);

    List<BookDto> getBookByCategoryName(String categoryName);

    List<BookDto> getBooksByAuthorName(String authorName);

    Integer coundBooksByAuthorName(String authorName);
}