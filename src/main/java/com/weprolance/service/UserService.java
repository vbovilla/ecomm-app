package com.weprolance.service;

import com.weprolance.dto.UserRequest;
import com.weprolance.dto.UserResponse;
import com.weprolance.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface UserService {
    List<UserResponse> fetchAllUsers();

    String addUser(@RequestBody UserRequest user);

    Optional<UserResponse> fetchUser(long id);

    boolean updateUser(long id, UserRequest user);

    boolean removeUser(long id);
}
