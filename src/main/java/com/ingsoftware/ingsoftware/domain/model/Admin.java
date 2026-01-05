package com.ingsoftware.ingsoftware.domain.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "admin")
@PrimaryKeyJoinColumn(referencedColumnName = "id")
public class Admin extends User{

    @Column(name = "alias")
    private String alias;
}
