package com.ingsoftware.ingsoftware.domain.model;


import com.ingsoftware.ingsoftware.domain.enumeration.Rolename;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@With
@Table(name = "role")
public class Roles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id", unique = true, nullable = false)
    private Long id;
    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private Rolename name;
}
