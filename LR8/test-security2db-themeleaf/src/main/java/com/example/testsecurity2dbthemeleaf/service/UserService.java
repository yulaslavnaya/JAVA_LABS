package com.example.testsecurity2dbthemeleaf.service;

import com.example.testsecurity2dbthemeleaf.dto.UserDto;
import com.example.testsecurity2dbthemeleaf.entity.User;

import java.util.List;

public interface UserService {

    void saveUser(UserDto user);

    User findUserByEmail(String email);

    List<UserDto> findAllUsers();
}
