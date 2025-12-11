package com.libraryManagementApp.controller;

import com.libraryManagementApp.dto.BookDto;
import com.libraryManagementApp.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;


// When we want to searching the any Result so we are using the @RequestParam ,
// and @PathVariable annotation as a different as compare to the @RequestParam.

@RestController
@RequestMapping("/api/v2/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @Value("${bookImage.path}")
    private String path;


    @PostMapping("/add")
    public ResponseEntity<BookDto> createBook(@RequestParam(value = "bookName") String name,
                                              @RequestParam(value = "bookPrice") Double bookPrice,
                                              @RequestParam(value = "bookImages") MultipartFile[] multipartFiles,
                                              @RequestParam(value = "userId") Long myId,
                                              @RequestParam(value = "authorId") Long authorId,
                                              @RequestParam(value = "categoryId") Long categoryId) throws IOException {

        BookDto book = new BookDto();
        book.setBookName(name);
        book.setBookPrice(bookPrice);

        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.createBook(book , myId,authorId, path ,multipartFiles,categoryId));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<BookDto>> getAllBooks() {

        return ResponseEntity.status(HttpStatus.OK).body(bookService.getAllBooks());
    }

    @GetMapping("/id/{Id}")
    public ResponseEntity<BookDto> getBookById(@PathVariable("Id") Long myId) {

        return new ResponseEntity<>(bookService.getBookById(myId) , HttpStatus.OK);
    }

    @GetMapping("/no/{pageNo}/size/{pageSize}")
    public ResponseEntity<List<BookDto>> getBookByPages(@PathVariable int pageNo , @PathVariable int pageSize ,
                                                        @RequestParam(value = "orderBy" , defaultValue = "title" , required = false) String orderBy,
                                                        @RequestParam(value = "sortDir" , defaultValue = "dsc" , required = false) String sortDir) {

        return  new ResponseEntity<>(bookService.getAllBookByPages(pageNo , pageSize , orderBy , sortDir) , HttpStatus.OK);
    }

    @PutMapping("/id/{Id}")
    public ResponseEntity<BookDto> updateBookById(@PathVariable("Id") Long myId , @RequestBody @Valid BookDto bookDto) {

        return new ResponseEntity<>(bookService.updateBookById(myId , bookDto) , HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/id/{Id}")
    public ResponseEntity<String> deleteBookById(@PathVariable("Id") Long myId) {

        bookService.deleteBookById(myId);
        return ResponseEntity.ok("Book has deleted successfully...");
    }

    @GetMapping("/search/book/name")
    public ResponseEntity<List<BookDto>> searchBookByTitle(@RequestParam(value = "bookName",defaultValue = "bookCategory",required = false) String name) {

        return new ResponseEntity<List<BookDto>>(bookService.searchBookByTitle(name),HttpStatus.OK);
    }

    @GetMapping("/search/user/email")
    public ResponseEntity<List<BookDto>> searchBookByUserEmail(@RequestParam("userEmailId") String userEmailId) {

        return new ResponseEntity<List<BookDto>>(bookService.getBookByUserEmail(userEmailId),HttpStatus.OK);
    }

    @GetMapping("/check/available/books")
    public ResponseEntity<String> checkAvailableBooks(@RequestParam(value = "bookName") String bookName) {

        return new ResponseEntity<String>(bookService.getAvailableBooks(bookName),HttpStatus.OK);
    }

    @GetMapping("/get/public/author/Name")
    public ResponseEntity<List<BookDto>> getAllBookByAuthorName(@RequestParam(value = "authorName") String authorName) {

        return new ResponseEntity<List<BookDto>>(bookService.getAllBooksByAuthorName(authorName),HttpStatus.OK);
    }

    @GetMapping("/public/get/books/by/category/name")
    public ResponseEntity<List<BookDto>> getBookByCategoryName(@RequestParam(value = "CategoryName") String categoryName) {

        return ResponseEntity.status(HttpStatus.OK).body(bookService.getBookByCategoryName(categoryName));
    }

    @GetMapping("/public/get/count/books/by/author/name")
    public ResponseEntity<Integer> countBooksByAuthorName(@RequestParam(value = "authorName") String authorName) {

        return ResponseEntity.status(HttpStatus.OK).body(bookService.coundBooksByAuthorName(authorName));
    }
}