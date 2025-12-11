package com.libraryManagementApp.service.Imp;

import com.libraryManagementApp.customException.IdNotFoundException;
import com.libraryManagementApp.dto.BookCopiesDto;
import com.libraryManagementApp.entity.BookCopiesEntity;
import com.libraryManagementApp.entity.BookEntity;
import com.libraryManagementApp.repository.BookRepository;
import com.libraryManagementApp.repository.CopiesRepository;
import com.libraryManagementApp.service.CopiesService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CopiesServiceImp implements CopiesService {

    @Value("${status}")
    private String status;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private CopiesRepository copiesRepository;

    @Override
    public BookCopiesDto createCopiesOfBooks(BookCopiesDto bookCopiesDto,Long bookId) {

        BookEntity book = bookRepository.findById(bookId).orElseThrow(() -> new IdNotFoundException("is not found!!!",bookId));

        BookCopiesEntity bookCopiesEntity = modelMapper.map(bookCopiesDto,BookCopiesEntity.class);
        bookCopiesEntity.setCopiesCreateTime(LocalDateTime.now());
        bookCopiesEntity.setCopiesUpdateTime(LocalDateTime.now());
        bookCopiesEntity.setBook(book);

        String barcode = UUID.randomUUID().toString();
        bookCopiesEntity.setBarCode(barcode);
        bookCopiesEntity.setCopyStatus(status);

        BookCopiesEntity createdCopies = copiesRepository.save(bookCopiesEntity);

        return modelMapper.map(createdCopies,BookCopiesDto.class);
    }

    @Override
    public List<BookCopiesDto> getAllCopiesOfBook() {

        List<BookCopiesEntity> bookCopiesList = copiesRepository.findAll();

        return bookCopiesList.stream()
                .map(bookCopiesEntity -> modelMapper.map(bookCopiesEntity, BookCopiesDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public BookCopiesDto getBookCopiesById(Long copiesId) {

        BookCopiesEntity bookCopies = copiesRepository.findById(copiesId).orElseThrow(() -> new IdNotFoundException("is not found",copiesId));

        return modelMapper.map(bookCopies, BookCopiesDto.class);
    }

    @Override
    public BookCopiesDto updateBookCopies(Long copiesId, BookCopiesDto bookCopiesDto) {

        BookCopiesEntity bookCopiesDto1 = copiesRepository.findById(copiesId).orElseThrow(() -> new IdNotFoundException("is not found!!!",copiesId));

        bookCopiesDto1.setCopiesCreateTime(LocalDateTime.now());
        bookCopiesDto1.setCopiesUpdateTime(LocalDateTime.now());

        String barcode = UUID.randomUUID().toString();
        bookCopiesDto1.setBarCode(barcode);
        bookCopiesDto1.setCopyStatus(bookCopiesDto.getCopyStatus());

        BookCopiesEntity updatedCopies = copiesRepository.save(bookCopiesDto1);
        return modelMapper.map(updatedCopies, BookCopiesDto.class);
    }

    public Integer countCopiesByBookName(String bookName){

        Integer bookCopiesEntity = copiesRepository.countByBookBookNameContaining(bookName);
        return bookCopiesEntity;
    }


    @Override
    public List<BookCopiesDto> getCopiesByPagination(int pageNo, int pageSize, String sortBy, String sortDirection) {

        Sort sort = sortDirection.equals("asc") ? Sort.by(Sort.Order.asc(sortBy)) : Sort.by(Sort.Order.desc(sortBy));

        Pageable pageable = PageRequest.of(pageNo,pageSize,sort);

        Page<BookCopiesEntity> bookCopiesPage = copiesRepository.findAll(pageable);

        List<BookCopiesEntity> ListOfBookCopies = bookCopiesPage.getContent();

        return ListOfBookCopies.stream()
                .map(bookCopiesEntity -> modelMapper.map(bookCopiesEntity,BookCopiesDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<BookCopiesDto> getBookByStatus(String copyStatus) {

        List<BookCopiesEntity> bookCopyEntityList = copiesRepository.findByCopyStatusContaining(copyStatus);

        return bookCopyEntityList.stream()
                .map(bookCopiesEntity -> modelMapper.map(bookCopiesEntity, BookCopiesDto.class))
                .collect(Collectors.toList());
    }
}