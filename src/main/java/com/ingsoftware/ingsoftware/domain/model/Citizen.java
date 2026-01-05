package com.ingsoftware.ingsoftware.domain.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Table(name = "citizen")
@PrimaryKeyJoinColumn(referencedColumnName = "id")
public class Citizen extends User {

    @Column(name = "alias")
    private String alias;

    @Column(name = "birthday_date")
    private Date birthdayDate;
}
