package com.ingsoftware.ingsoftware.service.impl;

import com.ingsoftware.ingsoftware.config.exception.ResourceNotFoundException;
import com.ingsoftware.ingsoftware.domain.model.User;
import com.ingsoftware.ingsoftware.domain.repository.UserRepository;
import com.ingsoftware.ingsoftware.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository usersRepository;

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Optional<User> getUserByEmail(String email) {
        Optional<User> optionalUser = this.usersRepository.getUserByEmail(email);
        if(optionalUser.isEmpty()){
            throw new ResourceNotFoundException("Usuario", email);
        }
        return optionalUser;
    }
}
