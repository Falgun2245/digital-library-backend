package com.libraryManagementApp.service;

import com.libraryManagementApp.dto.BookIssueDto;

import java.util.List;

public interface BookIssueService {

    BookIssueDto createBookIssue(BookIssueDto bookIssueDto , Long myId,Long bookId);

    List<BookIssueDto> getAllBookIssue();

    BookIssueDto getBookIssueById(Long id);

    BookIssueDto updateBookIssueById(Long id , BookIssueDto bookIssueDto);

    void deleteBookIssueById(Long id);

    List<BookIssueDto> BookIssueByPaging(int pageNo, int pageSize , String orderBy , String sortDir);

    List<BookIssueDto> searchByBookName(String bookName);

    List<BookIssueDto> getBookIssueByUserId(Long userId);

    List<BookIssueDto> getBookIssueByUserName(String name);

    List<BookIssueDto> getUserByBookIssue(String bookName);
}