package com.libraryManagementApp.service;

import com.libraryManagementApp.customException.AlreadyExistException;
import com.libraryManagementApp.dto.BookDto;
import com.libraryManagementApp.dto.UserDto;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface UserService {

    UserDto createUser(UserDto userDto , MultipartFile multipartFile , String path) throws AlreadyExistException, IOException;

    List<UserDto> getAllUser();

    UserDto getUserById(Long userId);

    UserDto updateUserById(Long userId , UserDto userDto);

    void deleteUserById(Long userId);

    UserDto getUserByName(String userName);

    List<BookDto> getBookByUser(Long userId);
}