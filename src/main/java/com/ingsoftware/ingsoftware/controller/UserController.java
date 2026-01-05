package com.ingsoftware.ingsoftware.controller;

import com.ingsoftware.ingsoftware.domain.dto.Admin.AdminResource;
import com.ingsoftware.ingsoftware.domain.dto.Admin.CreateAdminResource;
import com.ingsoftware.ingsoftware.domain.mapping.AdminMapper;
import com.ingsoftware.ingsoftware.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private AdminService adminService;
    @Autowired
    private AdminMapper adminMapper;

    @PostMapping(path = "/save-admin", produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<AdminResource> saveAdmin(@RequestBody CreateAdminResource resource) throws Exception {
        AdminResource admin = adminMapper.toResource(this.adminService.save(adminMapper.toModel(resource)));
        return new ResponseEntity<>(admin, HttpStatus.OK);
    }
}
