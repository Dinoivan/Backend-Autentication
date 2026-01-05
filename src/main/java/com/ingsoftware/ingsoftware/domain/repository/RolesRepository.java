package com.ingsoftware.ingsoftware.domain.repository;

import com.ingsoftware.ingsoftware.domain.enumeration.Rolename;
import com.ingsoftware.ingsoftware.domain.model.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RolesRepository extends JpaRepository<Roles, Integer> {

    Optional<Roles> findByName(Rolename rolname);
    boolean existsByName(Rolename rolname);
}
