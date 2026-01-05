package com.ingsoftware.ingsoftware.domain.repository;


import com.ingsoftware.ingsoftware.domain.model.Citizen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitizenRepository extends JpaRepository<Citizen, Integer> {

    Boolean existsByAlias(String alias);
    Boolean existsByEmail(String email);

    Citizen getCitizenById(Integer citizenId);
}
