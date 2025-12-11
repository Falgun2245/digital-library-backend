package com.libraryManagementApp.service.Imp;

import com.libraryManagementApp.customException.IdNotFoundException;
import com.libraryManagementApp.customException.NameNotFoundException;
import com.libraryManagementApp.dto.BookDto;
import com.libraryManagementApp.dto.BookIssueDto;
import com.libraryManagementApp.dto.UserDto;
import com.libraryManagementApp.entity.BookEntity;
import com.libraryManagementApp.entity.BookIssueEntity;
import com.libraryManagementApp.entity.UserEntity;
import com.libraryManagementApp.repository.BookIssueRepository;
import com.libraryManagementApp.repository.BookRepository;
import com.libraryManagementApp.repository.UserRepository;
import com.libraryManagementApp.service.BookIssueService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookIssueServiceImp implements BookIssueService {


    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookIssueRepository bookIssueRepository;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    public BookIssueDto createBookIssue(BookIssueDto bookIssueDto , Long userId,Long bookId) {

        BookEntity book = bookRepository.findById(bookId).orElseThrow(() -> new IdNotFoundException("is not found",bookId));
        UserEntity user = userRepository.findById(userId).orElseThrow(() -> new IdNotFoundException("is not found!!!" , userId));
        BookIssueEntity bookIssueEntity = modelMapper.map(bookIssueDto , BookIssueEntity.class);

        bookIssueEntity.setUser(user);
        bookIssueEntity.setBookIssueDate(LocalDateTime.now());
        bookIssueEntity.setBookReturnDate(LocalDateTime.now());
        bookIssueEntity.setBook(book);

        BookIssueEntity createdBookIssue = bookIssueRepository.save(bookIssueEntity);

        return modelMapper.map(createdBookIssue , BookIssueDto.class);
    }

    @Override
    public List<BookIssueDto> getAllBookIssue() {

        List<BookIssueEntity> getBookIssue = bookIssueRepository.findAll();

        return getBookIssue.stream()
                .map(bookIssueEntity -> modelMapper.map(bookIssueEntity , BookIssueDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public BookIssueDto getBookIssueById(Long id) {

        BookIssueEntity BookIssueId = bookIssueRepository.findById(id).orElseThrow(() -> new IdNotFoundException(" is not found!!!" , id));

        return modelMapper.map(BookIssueId , BookIssueDto.class);
    }

    @Override
    public BookIssueDto updateBookIssueById(Long id, BookIssueDto bookIssueDto) {

        BookIssueEntity bookIssueEntity = bookIssueRepository.findById(id).orElseThrow(() -> new IdNotFoundException("is not found!!!" , id));

        bookIssueEntity.setBookIssueName(bookIssueDto.getBookIssueName());
        bookIssueEntity.setBookIssueDate(LocalDateTime.now());

        BookIssueEntity updatedBookIssueEntity = bookIssueRepository.save(bookIssueEntity);

        return modelMapper.map(updatedBookIssueEntity , BookIssueDto.class);
    }

    @Override
    public void deleteBookIssueById(Long id) {

        bookIssueRepository.deleteById(id);
    }

    @Override
    public List<BookIssueDto> BookIssueByPaging(int pageNo, int pageSize , String orderBy , String sortDir) {

        Sort sort = sortDir.equals("asc") ? Sort.by(Sort.Order.asc(orderBy)) : Sort.by(Sort.Order.desc(orderBy));

        Pageable pageable = PageRequest.of(pageNo , pageSize , sort);

        Page<BookIssueEntity> bookIssueEntities = bookIssueRepository.findAll(pageable);
 
        List<BookIssueEntity> bookIssueContent = bookIssueEntities.getContent();

        return bookIssueContent.stream().
                map(bookIssueEntity -> modelMapper.map(bookIssueContent , BookIssueDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<BookIssueDto> searchByBookName(String bookName) {

        List<BookIssueEntity> bookIssueEntity = bookIssueRepository.findByBookIssueNameContaining(bookName);

        return bookIssueEntity.stream()
                .map(bookIssueEntity1 -> modelMapper.map(bookIssueEntity1 , BookIssueDto.class))
                .collect(Collectors.toList());
    }

    // RESTFUL API DESIGN NO : 3

    @Override
    public List<BookIssueDto> getBookIssueByUserId(Long userId) {

        List<BookIssueEntity> bookIssueEntity = bookIssueRepository.findByUserUserId(userId);

        return bookIssueEntity.stream()
                .map(bookIssueEntity1 -> modelMapper.map(bookIssueEntity1,BookIssueDto.class))
                .collect(Collectors.toList());
    }

    // RESTFUL API DESIGN NO : 4

    @Override
    public List<BookIssueDto> getBookIssueByUserName(String name) {

        List<BookIssueEntity> bookIssue = bookIssueRepository.findByUserUserName(name);

        return bookIssue.stream()
                .map(bookIssueEntity -> modelMapper.map(bookIssueEntity,BookIssueDto.class))
                .collect(Collectors.toList());
    }

    // RESTFUL API DESIGN NO : 6

    @Override
    public List<BookIssueDto> getUserByBookIssue(String bookName) {

        List<BookIssueEntity> bookIssueEntityList = bookIssueRepository.findByBookIssueNameContaining(bookName);

        return bookIssueEntityList.stream()
                .map(bookIssueEntity -> modelMapper.map(bookIssueEntity,BookIssueDto.class))
                .collect(Collectors.toList());

    }
}