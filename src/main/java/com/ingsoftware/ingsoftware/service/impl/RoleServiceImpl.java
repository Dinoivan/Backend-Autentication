package com.ingsoftware.ingsoftware.service.impl;

import com.ingsoftware.ingsoftware.domain.enumeration.Rolename;
import com.ingsoftware.ingsoftware.domain.model.Roles;
import com.ingsoftware.ingsoftware.domain.repository.RolesRepository;
import com.ingsoftware.ingsoftware.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RolesRepository roleRepository;
    private static String[] DEFAULT_ROLES = { "Role_Citizen","Role_Admin"};
    @Override
    public List<Roles> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Optional<Roles> findByName(Rolename rolname) {
        return this.roleRepository.findByName(rolname);
    }

    @Override
    public void seed() {
        Arrays.stream(DEFAULT_ROLES).forEach(name -> {
            Rolename roleName = Rolename.valueOf(name);
            if(!roleRepository.existsByName(roleName)) {
                roleRepository.save((new Roles()).withName(roleName));
            }
        } );
    }
}
