package com.weprolance.controller;

import com.weprolance.dto.UserRequest;
import com.weprolance.dto.UserResponse;
import com.weprolance.entity.User;
import com.weprolance.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

//    public UserController(UserService userService) {
//        this.userService = userService;
//    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userService.fetchAllUsers();
        if (users.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(users, HttpStatus.OK);
        }


    }

    @PostMapping("/users")
    public ResponseEntity<String> createUser(@RequestBody UserRequest user) {
        userService.addUser(user);
        return new ResponseEntity<>("User created successfully.", HttpStatus.OK);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable("userId") long id) {
        Optional<UserResponse> userOptional = userService.fetchUser(id);
        if (userOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            return new ResponseEntity<>(userOptional.get(), HttpStatus.OK);
        }
    }

    @PutMapping("/users/{userId}")
    public ResponseEntity<String> updateUser(@PathVariable("userId") long id, @RequestBody UserRequest user) {
        boolean userUpdated = userService.updateUser(id, user);
        if (!userUpdated) {
            return ResponseEntity.notFound().build();
        } else {
            return new ResponseEntity<>("User Updated Successfully.", HttpStatus.OK);
        }
    }

    @DeleteMapping("/users/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable("userId") long id) {
        boolean userDeleted = userService.removeUser(id);
        if (!userDeleted) {
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>("User Deleted Successfully.", HttpStatus.OK);
    }
}
