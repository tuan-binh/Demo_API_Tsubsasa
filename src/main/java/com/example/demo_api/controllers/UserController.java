package com.example.demo_api.controllers;

import com.example.demo_api.dto.UserList;
import com.example.demo_api.models.User;
import com.example.demo_api.repositories.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController // ResponseBody + Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private IUserRepository userRepository;

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return new ResponseEntity<>(
                userRepository.findAll(),
                HttpStatus.OK
        );
    }
    // OK - thành công
    // thêm mới -> CREATED - 201
    // update OK
    // delete OK
    @GetMapping(value = "/xml",produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<UserList> getAllUsersWithXML() {
        return new ResponseEntity<>(
                UserList.builder()
                        .users(userRepository.findAll())
                        .build(),
                HttpStatus.OK
        );
    }

}
