package com.libraryManagementApp.controller;

import com.libraryManagementApp.customException.AlreadyExistException;
import com.libraryManagementApp.dto.BookDto;
import com.libraryManagementApp.dto.UserDto;
import com.libraryManagementApp.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Value("image.path")
    private String path;

    @PostMapping("/add")
    public ResponseEntity<UserDto> createUser(@RequestParam(value = "userName") String Name ,
                                              @RequestParam(value = "userEmailId") String email ,
                                              @RequestParam(value = "userPassword") String password ,
                                              @RequestParam(value = "userAddress") String address ,
                                              @RequestParam(value = "userPhoneNo") String phoneNo ,
                                              @RequestParam(value = "userImage") MultipartFile multipartFile) throws AlreadyExistException, IOException {

        UserDto user = new UserDto();
        user.setUserName(Name);
        user.setUserAddress(address);
        user.setUserPassword(password);
        user.setUserEmailId(email);
        user.setUserPhoneNo(phoneNo);

        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(user , multipartFile , path));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<UserDto>> getAllUser() {

        return new ResponseEntity<>(userService.getAllUser() , HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<UserDto> searchUserByName(@RequestParam(value = "userName" , defaultValue = "Something went wrong!!!" , required = false) String userName) {

        return new ResponseEntity<>(userService.getUserByName(userName) , HttpStatus.FOUND);
    }

    @GetMapping("/id/{Id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable("Id") Long myId) {

        return ResponseEntity.status(HttpStatus.OK).body(userService.getUserById(myId));
    }

    @PutMapping("/id/{Id}")
    public ResponseEntity<UserDto> modifyUserById(@PathVariable("Id") Long myId , @RequestBody @Valid UserDto userDto) {

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(userService.updateUserById(myId , userDto));
    }

    @DeleteMapping("/id/{myId}")
    public ResponseEntity<String> deleteUserById(@PathVariable Long myId) {

        userService.deleteUserById(myId);

        return ResponseEntity.ok("user has deleted successfully with ID : " + myId);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookDto>> getBooksByUser(@PathVariable Long userId) {

        return ResponseEntity.status(HttpStatus.OK).body(userService.getBookByUser(userId));
    }
}
