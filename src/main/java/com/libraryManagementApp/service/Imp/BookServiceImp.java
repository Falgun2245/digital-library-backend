package com.libraryManagementApp.service.Imp;

import com.libraryManagementApp.customException.IdNotFoundException;
import com.libraryManagementApp.dto.BookDto;
import com.libraryManagementApp.entity.AuthorEntity;
import com.libraryManagementApp.entity.BookEntity;
import com.libraryManagementApp.entity.CategoryEntity;
import com.libraryManagementApp.entity.UserEntity;
import com.libraryManagementApp.repository.*;
import com.libraryManagementApp.service.BookService;
import com.libraryManagementApp.service.ImageService;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

// when We are using the Pagination at that time **Note this Point Pagination is useful when we have multiple like -->
// same posts we have so we can use pagination, But we have unique filed so we do not need of it.

@Service
public class BookServiceImp implements BookService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookIssueRepository bookIssueRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ImageService imageService;

    @Autowired
    private ModelMapper modelMapper;

    Logger logger = LoggerFactory.getLogger(BookServiceImp.class);

    @Override
    public BookDto createBook(BookDto book , Long authorId ,Long myId , String path , MultipartFile[] multipartFiles,Long categoryId) throws IOException {

        UserEntity user = userRepository.findById(myId).orElseThrow(() -> new IdNotFoundException("is not Found!!!" , myId));

        AuthorEntity author  = authorRepository.findById(authorId).orElseThrow(() -> new IdNotFoundException("is not found!!!",myId));

        CategoryEntity category = categoryRepository.findById(categoryId).orElseThrow(() -> new IdNotFoundException("is not found!!!",categoryId));

        BookEntity bookEntity = modelMapper.map(book , BookEntity.class);

        bookEntity.setCategory(category);
        bookEntity.setAuthor(author);
        bookEntity.setUser(user);
        bookEntity.setBookImages(imageService.bookImages(path , multipartFiles));

        bookEntity.setBookCreateTime(LocalDateTime.now());
        bookEntity.setBookUpdateTime(LocalDateTime.now());

        BookEntity createdBook = bookRepository.save(bookEntity);

        return modelMapper.map(createdBook , BookDto.class);
    }

    @Override
    public List<BookDto> getAllBooks() {

        List<BookEntity> bookEntityList = bookRepository.findAll();

        return bookEntityList.stream()
                .map(bookEntity -> modelMapper.map(bookEntity , BookDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public BookDto getBookById(Long myId) {

        BookEntity book = bookRepository.findById(myId).orElseThrow(() -> new IdNotFoundException("is not Found!!!" , myId));

        return modelMapper.map(book , BookDto.class);
    }

    @Override
    public List<BookDto> searchBookByTitle(String name) {

        List<BookEntity> book = bookRepository.findByBookNameContainingIgnoreCase(name);

        return book.stream()
                .map(book1 -> modelMapper.map(book1, BookDto.class))
                .collect(Collectors.toList());
    }

    // RESTFUL API DESIGN NO : 1
    @Override
    public List<BookDto> getBookByUserEmail(String userEmailId) {

        List<BookEntity> bookEntity = bookRepository.findByUserUserEmailId(userEmailId);

        return bookEntity.stream()
                .map(book -> modelMapper.map(book, BookDto.class))
                .collect(Collectors.toList());
    }
    // RESTFUL API DESIGN NO : 3

    @Override
    public String getAvailableBooks(String bookName) {

        List<BookEntity> bookAvailable = bookRepository.findByBookName(bookName);

        if(!bookAvailable.isEmpty()) {

            return "book is available";
        }
        else {

            return "book is not available";
        }
    }

    @Override
    public List<BookDto> getAllBooksByAuthorName(String authorName) {

        List<BookEntity> book = bookRepository.findByAuthorAuthorName(authorName);

        return book.stream().map(book1 -> modelMapper.map(book1, BookDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<BookDto> getBookByCategoryName(String categoryName) {

        List<BookEntity> bookEntityList = bookRepository.findByCategoryCategoryNameContaining(categoryName);

        return bookEntityList.stream()
                .map(book -> modelMapper.map(book,BookDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<BookDto> getBooksByAuthorName(String authorName) {

        List<BookEntity> bookEntityList = bookRepository.findByAuthorAuthorNameContaining(authorName);

        return bookEntityList.stream()
                .map(bookEntity -> modelMapper.map(bookEntity,BookDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public Integer coundBooksByAuthorName(String authorName) {

        Integer countBooks = bookRepository.countByAuthorAuthorNameContaining(authorName);

        return countBooks;
    }

    @Override
    public BookDto updateBookById(Long myId, BookDto bookDto) {

        BookEntity book = bookRepository.findById(myId).orElseThrow(() -> new IdNotFoundException("is not Found!!!" , myId));

        book.setBookName(bookDto.getBookName());
        book.setBookUpdateTime(LocalDateTime.now());

        BookEntity updatedBook = bookRepository.save(book);

        return modelMapper.map(updatedBook , BookDto.class);
    }

    @Override
    public void deleteBookById(Long myId) {

        bookRepository.deleteById(myId);
    }

    @Override
    public List<BookDto> getAllBookByPages(int pageNo, int pageSize , String orderBy , String sortDir) {

        Sort sort = sortDir.equals("asc") ? Sort.by(Sort.Order.asc(orderBy)) : Sort.by(Sort.Order.desc(orderBy));

        Pageable pageable = PageRequest.of(pageNo , pageSize , sort);

        Page<BookEntity> page = bookRepository.findAll(pageable);

        List<BookEntity> book = page.getContent();

        return book.stream()
                .map(bookEntity -> modelMapper.map(bookEntity , BookDto.class))
                .collect(Collectors.toList());
    }
}