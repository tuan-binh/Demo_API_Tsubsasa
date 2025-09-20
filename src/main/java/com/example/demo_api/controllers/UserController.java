package com.example.demo_api.controllers;

import com.example.demo_api.dto.UserList;
import com.example.demo_api.models.User;
import com.example.demo_api.repositories.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // ResponseBody + Controller
@RequestMapping("/api/v1/users") // products, categories,
public class UserController {

    @Autowired
    private IUserRepository userRepository;

    @GetMapping
    public ResponseEntity<Page<User>> getAllUsers(@RequestParam(name = "search",defaultValue = "") String search,
                                                  @PageableDefault(page = 0,size = 5,sort = "id",direction = Sort.Direction.ASC) Pageable pageable
                                                  ) {
        return new ResponseEntity<>(
                userRepository.findAllByFullNameContains(search,pageable),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        // spring mvc dto -> entity
        // api dto -> entity
        User newUser = userRepository.save(user);
        return new ResponseEntity<>(
                newUser,
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        User updatedUser = userRepository.findById(id).orElse(null);
        if(updatedUser != null) {
            updatedUser.setFullName(user.getFullName());
            updatedUser.setUsername(user.getUsername());
            updatedUser.setPassword(user.getPassword());
            updatedUser = userRepository.save(updatedUser);
        }
        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<User> deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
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
