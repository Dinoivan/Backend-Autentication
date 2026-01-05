package com.ingsoftware.ingsoftware.service;

import com.ingsoftware.ingsoftware.domain.model.User;

import java.util.Optional;

public interface UserService {

    Optional<User> getUserByEmail(String email);
}
