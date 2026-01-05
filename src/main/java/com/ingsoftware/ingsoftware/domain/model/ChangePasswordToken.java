package com.ingsoftware.ingsoftware.domain.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "change_password_token")
public class ChangePasswordToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "change_password_token_id")
    private Integer id;

    @Column(name = "token", nullable = false, length = 6)
    private Integer token;

    @OneToOne(targetEntity = User.class)
    @JoinColumn(name = "user_id")
    private User users;

}
