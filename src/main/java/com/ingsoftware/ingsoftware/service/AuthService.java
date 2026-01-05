package com.ingsoftware.ingsoftware.service;

import com.ingsoftware.ingsoftware.domain.dto.Jwt.ChangePasswordResource;
import com.ingsoftware.ingsoftware.domain.dto.Jwt.LoginResource;
import com.ingsoftware.ingsoftware.domain.dto.Jwt.TokenResource;
import com.ingsoftware.ingsoftware.domain.model.Admin;
import com.ingsoftware.ingsoftware.domain.model.Citizen;
import com.ingsoftware.ingsoftware.domain.model.Roles;

public interface AuthService {

    Roles getCitizenRole() throws Exception;
    Roles getAdminRole() throws Exception;
    Citizen registerCitizen(Citizen request) throws Exception;
    Admin registerAdmin(Admin request) throws Exception;
    TokenResource login(LoginResource loginResource) throws Exception;
    String requestPasswordChange(String email) throws Exception;
    String updatePassword(ChangePasswordResource request) throws Exception;
}
