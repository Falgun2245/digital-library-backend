package com.libraryManagementApp.service;

import com.libraryManagementApp.dto.BookCopiesDto;
import com.libraryManagementApp.enums.CopyStatus;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface CopiesService {

    BookCopiesDto createCopiesOfBooks(BookCopiesDto bookCopiesDto,Long bookId);

    List<BookCopiesDto> getAllCopiesOfBook();

    BookCopiesDto getBookCopiesById(Long copiesId);

    BookCopiesDto updateBookCopies(Long copiesId, BookCopiesDto bookCopiesDto);

    Integer countCopiesByBookName(String bookName);

    List<BookCopiesDto> getCopiesByPagination(int pageNo, int pageSize, String sortBy, String sortDirection);

    List<BookCopiesDto> getBookByStatus(String copyStatus);
}