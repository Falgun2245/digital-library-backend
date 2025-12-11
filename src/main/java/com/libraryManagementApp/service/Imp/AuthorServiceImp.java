package com.libraryManagementApp.service.Imp;

import com.libraryManagementApp.customException.IdNotFoundException;
import com.libraryManagementApp.dto.AuthorDto;
import com.libraryManagementApp.entity.AuthorEntity;
import com.libraryManagementApp.entity.CategoryEntity;
import com.libraryManagementApp.repository.AuthorRepository;
import com.libraryManagementApp.repository.CategoryRepository;
import com.libraryManagementApp.service.AuthorService;
import com.libraryManagementApp.service.ImageService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthorServiceImp implements AuthorService {

    @Autowired
    CategoryRepository categoryRepository;

    @Autowired
    private ImageService imageService;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public AuthorDto addAuthor(AuthorDto authorDto, String filePath, MultipartFile multipartFile,Long categoryId) throws IOException {

        CategoryEntity category = categoryRepository.findById(categoryId).orElseThrow(() -> new IdNotFoundException("is not found!!!",categoryId));

        AuthorEntity author = modelMapper.map(authorDto,AuthorEntity.class);
        author.setAuthorCreateTime(LocalDateTime.now());
        author.setAuthorUpdateTime(LocalDateTime.now());
        author.setAuthorImage(imageService.authorImage(filePath,multipartFile));
        author.setCategory(category);

        AuthorEntity saveAuthor = authorRepository.save(author);

        return modelMapper.map(saveAuthor,AuthorDto.class);
    }

    @Override
    public List<AuthorDto> getAllAuthor() {

        List<AuthorEntity> readAllAuthor = authorRepository.findAll();

        return readAllAuthor.stream()
                .map(authorEntity -> modelMapper.map(authorEntity,AuthorDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public AuthorDto getAuthorById(Long authorId) {

        AuthorEntity author = authorRepository.findById(authorId).orElseThrow(() -> new IdNotFoundException("is not found",authorId));

        return modelMapper.map(author,AuthorDto.class);
    }

    @Override
    public AuthorDto updateAuthorById(Long authorId,AuthorDto authorDto) {

        AuthorEntity author = authorRepository.findById(authorId).orElseThrow(() -> new IdNotFoundException("is not found!!!",authorId));

        author.setAuthorName(authorDto.getAuthorName());
        author.setAuthorUpdateTime(LocalDateTime.now());
        author.setAuthorCreateTime(LocalDateTime.now());

        AuthorEntity savedAuthor = authorRepository.save(author);

        return modelMapper.map(savedAuthor, AuthorDto.class);
    }

    @Override
    public List<AuthorDto> getAllAuthorsByCategoryName(String categoryName) {

        List<AuthorEntity> authorEntityList = authorRepository.findByCategoryCategoryNameContaining(categoryName);

        return authorEntityList.stream()
                .map(authorEntity -> modelMapper.map(authorEntity, AuthorDto.class))
                .collect(Collectors.toList());
    }
}