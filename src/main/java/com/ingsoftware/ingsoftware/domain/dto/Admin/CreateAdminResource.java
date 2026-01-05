package com.ingsoftware.ingsoftware.domain.dto.Admin;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAdminResource {

    private String alias;
    private String firstname;
    private String lastname;
    private String fullname;
    private String email;
    private String password;
}
