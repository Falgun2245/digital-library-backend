package com.libraryManagementApp.controller;

import com.libraryManagementApp.dto.BookCopiesDto;
import com.libraryManagementApp.service.CopiesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v8/copies")
public class CopiesController {

    @Autowired
    private CopiesService copiesService;

    @PostMapping("/admin/create/copies/book/{bookId}")
    public ResponseEntity<BookCopiesDto> createCopies(BookCopiesDto bookCopiesDto,
                                                      @PathVariable("bookId") Long bookId) {

        return ResponseEntity.status(HttpStatus.CREATED).body(copiesService.createCopiesOfBooks(bookCopiesDto,bookId));
    }

    @GetMapping("/admin/getAll/copies")
    public ResponseEntity<List<BookCopiesDto>> getAllCopies() {

        return new ResponseEntity<List<BookCopiesDto>>(copiesService.getAllCopiesOfBook(), HttpStatus.OK);
    }

    @GetMapping("/admin/get/copies/{copiesId}")
    public ResponseEntity<BookCopiesDto> getCopiesById(@PathVariable("copiesId") Long copiesId) {

        return ResponseEntity.status(HttpStatus.OK).body(copiesService.getBookCopiesById(copiesId));
    }

    @PutMapping("/admin/update/book/copies/{copiesId}")
    public ResponseEntity<BookCopiesDto> modifyBookCopies(@PathVariable("copiesId") Long copiesId,
                                                          @RequestBody BookCopiesDto bookCopiesDto) {

        return new ResponseEntity<BookCopiesDto>(copiesService.updateBookCopies(copiesId,bookCopiesDto),HttpStatus.OK);
    }

    @GetMapping("/admin/count/book/copies")
    public ResponseEntity<Integer> countCopiesByBookName(@RequestParam(value = "bookName") String bookName) {

        return ResponseEntity.status(HttpStatus.OK).body(copiesService.countCopiesByBookName(bookName));
    }



    @GetMapping("/copies/pagination")
    public ResponseEntity<List<BookCopiesDto>> copiesByPagination(@RequestParam(value = "no",defaultValue = "0",required = false) int pageNo,
                                                            @RequestParam(value = "size",defaultValue = "2",required = false) int pageSize,
                                                            @RequestParam(value = "sortBy",defaultValue = "copyStatus",required = false) String sortBy,
                                                            @RequestParam(value = "direction",defaultValue = "asc",required = false) String sortDirection) {

        return new ResponseEntity<List<BookCopiesDto>>(copiesService.getCopiesByPagination(pageNo,pageSize,sortBy,sortDirection),HttpStatus.OK);
    }

    @GetMapping("/public/search/book/name/by/status")
    public ResponseEntity<List<BookCopiesDto>> getBookByStatus(@RequestParam(value = "copyStatus") String copyStatus) {

        List<BookCopiesDto> getStatus = copiesService.getBookByStatus(copyStatus);
        return ResponseEntity.status(HttpStatus.OK).body(getStatus);
    }
}