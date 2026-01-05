package com.ingsoftware.ingsoftware.domain.repository;

import com.ingsoftware.ingsoftware.domain.model.Admin;
import com.ingsoftware.ingsoftware.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Integer> {

    Boolean existsByAlias(String alias);
    Boolean existsByEmail(String email);

}
