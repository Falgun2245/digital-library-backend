package com.libraryManagementApp.service.Imp;

import com.libraryManagementApp.customException.AlreadyExistException;
import com.libraryManagementApp.customException.IdNotFoundException;
import com.libraryManagementApp.customException.NameNotFoundException;
import com.libraryManagementApp.dto.BookDto;
import com.libraryManagementApp.dto.UserDto;
import com.libraryManagementApp.entity.BookEntity;
import com.libraryManagementApp.entity.UserEntity;
import com.libraryManagementApp.repository.BookRepository;
import com.libraryManagementApp.repository.UserRepository;
import com.libraryManagementApp.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImp implements UserService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ImageServiceImp imageServiceImp;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public UserDto createUser(UserDto userDto , MultipartFile multipartFile , String path) throws AlreadyExistException, IOException {

        UserEntity userEntity = modelMapper.map(userDto , UserEntity.class);

        if(ExistByPhoneNo(userEntity.getUserPhoneNo())) {

            throw new AlreadyExistException("phone no is already Exist!!!");
        }

        if(ExistByEmailId(userEntity.getUserEmailId())) {

            throw new AlreadyExistException("User Email Id is already Exist!!!");
        }

        userEntity.setUserImage(imageServiceImp.userImage(path , multipartFile));
        userEntity.setUserCreateTime(LocalDateTime.now());
        userEntity.setUserUpdateTime(LocalDateTime.now());

        UserEntity createdUser = userRepository.save(userEntity);

        return modelMapper.map(createdUser , UserDto.class);
    }

    @Override
    public List<UserDto> getAllUser() {

        List<UserEntity> userEntity = userRepository.findAll();

        return userEntity.stream()
                .map(userEntity1 -> modelMapper.map(userEntity1 , UserDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public UserDto getUserById(Long userId) {

        UserEntity userEntity = userRepository.findById(userId).orElseThrow(() -> new IdNotFoundException(" is not found!!!" , userId));

        return modelMapper.map(userEntity , UserDto.class);
    }

    @Override
    public UserDto updateUserById(Long userId, UserDto userDto) {

        UserEntity user = userRepository.findById(userId).orElseThrow(() -> new IdNotFoundException(" is not found!!!" , userId));

        user.setUserName(userDto.getUserName());
        user.setUserPassword(userDto.getUserPassword());
        user.setUserAddress(userDto.getUserAddress());
        user.setUserPhoneNo(userDto.getUserPhoneNo());
        user.setUserEmailId(userDto.getUserEmailId());
        user.setUserUpdateTime(LocalDateTime.now());

        UserEntity updatedUser = userRepository.save(user);
        return modelMapper.map(updatedUser , UserDto.class);
    }

    @Override
    public void deleteUserById(Long userId) {

        if((!userRepository.existsById(userId))) {

            throw new IdNotFoundException(" is not found!!!" , userId);
        }
        userRepository.deleteById(userId);
    }

    @Override
    public UserDto getUserByName(String userName) {

        UserEntity userEntity = userRepository.findByUserNameContaining(userName);

        return modelMapper.map(userEntity , UserDto.class);
    }

    @Override
    public List<BookDto> getBookByUser(Long userId) {

        UserEntity user = userRepository.findById(userId).orElseThrow(() -> new IdNotFoundException("is not found",userId));

        List<BookEntity> book = bookRepository.findByUser(user);

        return book.stream()
                .map(book1 -> modelMapper.map(book1, BookDto.class))
                .collect(Collectors.toList());
    }

    public boolean ExistByPhoneNo(String userPhoneNo) {

        return userRepository.findByUserPhoneNo(userPhoneNo).isPresent();
    }

    public boolean ExistByEmailId(String userEmailId) {

        return userRepository.findByUserEmailId(userEmailId).isPresent();
    }
}