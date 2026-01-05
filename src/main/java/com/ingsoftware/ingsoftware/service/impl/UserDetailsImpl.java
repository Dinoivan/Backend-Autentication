package com.ingsoftware.ingsoftware.service.impl;

import com.ingsoftware.ingsoftware.domain.model.PrincipalUser;
import com.ingsoftware.ingsoftware.domain.model.User;
import com.ingsoftware.ingsoftware.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class UserDetailsImpl implements UserDetailsService {

    @Autowired
    UserService userService;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<User> optionalUser = userService.getUserByEmail(email);
        if(optionalUser.isEmpty()){
            throw new UsernameNotFoundException(String.format("No se encontró ningun usuario con email %s", email));
        }

        return PrincipalUser.build(optionalUser.get());
    }
}
