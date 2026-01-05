package com.ingsoftware.ingsoftware.service;

import com.ingsoftware.ingsoftware.domain.enumeration.Rolename;
import com.ingsoftware.ingsoftware.domain.model.Roles;

import java.util.List;
import java.util.Optional;

public interface RoleService {

    List<Roles> getAllRoles();
    Optional<Roles> findByName(Rolename rolname);
    void seed();
}
