package com.ingsoftware.ingsoftware.service;

import com.ingsoftware.ingsoftware.domain.model.ChangePasswordToken;

public interface ChangePasswordTokenService {

    Integer generateNewToken() throws Exception;
    ChangePasswordToken save(ChangePasswordToken request) throws Exception;
}
