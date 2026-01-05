package com.ingsoftware.ingsoftware.domain.dto.Jwt;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResource {

    @NotBlank
    private String email;
    @NotBlank
    private String password;
}
