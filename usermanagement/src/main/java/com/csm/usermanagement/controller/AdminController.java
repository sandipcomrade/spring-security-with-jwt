package com.csm.usermanagement.controller;

import com.csm.usermanagement.model.ResponseDTO;
import com.csm.usermanagement.model.UserDTO;
import com.csm.usermanagement.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    public AdminService adminService;

    @PostMapping("/add-user")
    public ResponseEntity<ResponseDTO<UserDTO>> addUser(@RequestBody UserDTO userDTO){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(adminService.addUser(userDTO));
    }

}
