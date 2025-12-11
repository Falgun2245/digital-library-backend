package com.libraryManagementApp.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.libraryManagementApp.dto.BookIssueDto;
import com.libraryManagementApp.service.BookIssueService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v3/issues")
public class BookIssueController {

    private Logger logger = LoggerFactory.getLogger(BookIssueController.class);

    private BookIssueService bookIssueService;

    @Autowired
    public BookIssueController(BookIssueService bookIssueService) {

        this.bookIssueService = bookIssueService;
    }

    @PostMapping("/create/user/{userId}/book/{bookId}")
    public ResponseEntity<BookIssueDto> createBookIssue(@RequestBody @Valid BookIssueDto bookIssueDto ,
                                                        @PathVariable("userId") Long userId,
                                                        @PathVariable("bookId") Long bookId
                                                       ) {

         return ResponseEntity.status(HttpStatus.CREATED).body(bookIssueService.createBookIssue(bookIssueDto,userId,bookId));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<BookIssueDto>> getAllBookIssue() {

        return new ResponseEntity<>(bookIssueService.getAllBookIssue() , HttpStatus.OK);
    }

    @GetMapping("/id/{myId}")
    public ResponseEntity<BookIssueDto> getBookIssueById(@PathVariable("myId") Long id) {

        return  ResponseEntity.status(HttpStatus.OK).body(bookIssueService.getBookIssueById(id));
    }

    @GetMapping("/pageNo/{no}/pageSize/{size}")
    public ResponseEntity<List<BookIssueDto>> BookIssueByPage(@PathVariable("no") int pageNo ,@PathVariable("size") int pageSize ,
                                                              @RequestParam(value = "orderBy") String orderBy ,
                                                              @RequestParam(value = "sortDir") String sortDir) {

        return ResponseEntity.status(HttpStatus.MULTI_STATUS).body(bookIssueService.BookIssueByPaging(pageNo , pageSize , orderBy , sortDir));
    }

    @GetMapping("/search")
    public ResponseEntity<List<BookIssueDto>> searchByBookName(@RequestParam(value = "bookIssueName") String bookName) {

        return ResponseEntity.status(HttpStatus.OK).body(bookIssueService.searchByBookName(bookName));
    }

    @PutMapping("/id/{Id}")
    public ResponseEntity<BookIssueDto> updateBookIssueById(@PathVariable("Id") Long myId  , @RequestBody @Valid BookIssueDto bookIssueDto) {

        return new ResponseEntity(bookIssueService.updateBookIssueById(myId , bookIssueDto) , HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/id/{myId}")
    public ResponseEntity<String> deleteBookIssueById(@PathVariable("myId") Long id) {

        logger.info("Book has Deleted Successfully with id : {} ", id);
        bookIssueService.deleteBookIssueById(id);
        return ResponseEntity.ok("Issued Book has Deleted Successfully...");
    }

    @GetMapping("/bookIssue/by/user/name")
    public ResponseEntity<List<BookIssueDto>> findBookIssesByUserName(@RequestParam(value = "userName") String userName) {

        return ResponseEntity.status(HttpStatus.OK).body(bookIssueService.getBookIssueByUserName(userName));
    }

    @GetMapping("/bookIssue/by/user/id")
    public ResponseEntity<List<BookIssueDto>> findBookIssuesByUserId(@RequestParam(value = "userId") Long id) {

        return ResponseEntity.status(HttpStatus.OK).body(bookIssueService.getBookIssueByUserId(id));
    }

    @GetMapping("/user/data/by/bookIssue")
    public ResponseEntity<List<BookIssueDto>> getUserByBookIssue(@RequestParam(value = "bookIssueName") String bookName) {

        return ResponseEntity.status(HttpStatus.OK).body(bookIssueService.getUserByBookIssue(bookName));
    }
}