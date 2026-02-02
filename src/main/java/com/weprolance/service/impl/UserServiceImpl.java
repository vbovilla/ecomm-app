package com.weprolance.service.impl;

import com.weprolance.dto.AddressDTO;
import com.weprolance.dto.UserRequest;
import com.weprolance.dto.UserResponse;
import com.weprolance.entity.Address;
import com.weprolance.entity.User;
import com.weprolance.repository.UserRepository;
import com.weprolance.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
//@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

//    List<User> users = new ArrayList<>();

    public List<UserResponse> fetchAllUsers() {
//        return users;
//        return userRepository.findAll();
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(u -> mapToUserResponse(u))
                .toList();
    }

    public String addUser(UserRequest user) {
//        users.add(user);

        userRepository.save(mapUserRequestToUser(user));
        return "User added successfully";
    }

    @Override
    public Optional<UserResponse> fetchUser(long id) {
//        return users.stream()
//                .filter(user -> user.getId() == id)
//                .findFirst()
//                .orElse(null);

//        return users.stream()
//                .filter(u -> u.getId() == id)
//                .findFirst();

//        return userRepository.findById(id);
        return userRepository.findById(id).map(this::mapToUserResponse);
    }

    @Override
    public boolean updateUser(long id, UserRequest user) {
        Optional<UserResponse> existingUserOptional = fetchUser(id);
        if (existingUserOptional.isEmpty()) return false;

        // merge values from user into existing user
        UserResponse existingUser = existingUserOptional.get();
        BeanUtils.copyProperties(user, existingUser);
        // check if updating existingUser will automatically save the changes.
        User user1 = mapUserResponseToUser(existingUser);
        userRepository.save(user1);
        return true;

    }

    @Override
    public boolean removeUser(long id) {
        Optional<UserResponse> existingUserOptional = fetchUser(id);
        if (existingUserOptional.isEmpty()) return false;

//        users.remove(existingUserOptional.get());
        userRepository.deleteById(id);
        return true;
    }

    private UserResponse mapToUserResponse(User user) {
        UserResponse userResponse = new UserResponse();
//        BeanUtils.copyProperties(user, userResponse);
        userResponse.setId(String.valueOf(user.getId()));
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setEmail(user.getEmail());
        userResponse.setRole(user.getRole());
        userResponse.setPhoneNumber(String.valueOf(user.getPhoneNumber()));

        if (user.getAddress() != null) {
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setStreet(user.getAddress().getStreet());
            addressDTO.setCity(user.getAddress().getCity());
            addressDTO.setState(user.getAddress().getState());
            addressDTO.setCountry(user.getAddress().getCountry());
            addressDTO.setZipcode(user.getAddress().getZipcode());
            userResponse.setAddress(addressDTO);
        }

        return userResponse;
    }

    private User mapUserRequestToUser(UserRequest userRequest) {
        User user = new User();
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhoneNumber(userRequest.getPhoneNumber());

        if (userRequest.getAddress() != null) {
            Address address = new Address();
            address.setStreet(userRequest.getAddress().getStreet());
            address.setCity(userRequest.getAddress().getCity());
            address.setState(userRequest.getAddress().getState());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setZipcode(userRequest.getAddress().getZipcode());
            user.setAddress(address);
        }
        return user;
    }

    private User mapUserResponseToUser(UserResponse userResponse) {
        User user = new User();
        user.setFirstName(userResponse.getFirstName());
        user.setLastName(userResponse.getLastName());
        user.setEmail(userResponse.getEmail());
        user.setPhoneNumber(userResponse.getPhoneNumber());

        if (userResponse.getAddress() != null) {
            Address address = new Address();
            address.setStreet(userResponse.getAddress().getStreet());
            address.setCity(userResponse.getAddress().getCity());
            address.setState(userResponse.getAddress().getState());
            address.setCountry(userResponse.getAddress().getCountry());
            address.setZipcode(userResponse.getAddress().getZipcode());

            user.setAddress(address);
        }

        return user;
    }
}
