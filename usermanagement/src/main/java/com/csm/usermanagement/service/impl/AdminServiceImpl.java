package com.csm.usermanagement.service.impl;

import com.csm.usermanagement.constant.Role;
import com.csm.usermanagement.constant.UserStatus;
import com.csm.usermanagement.entity.Users;
import com.csm.usermanagement.model.ResponseDTO;
import com.csm.usermanagement.model.UserDTO;
import com.csm.usermanagement.repository.UserRepository;
import com.csm.usermanagement.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Override
    public ResponseDTO<UserDTO> addUser(UserDTO userDTO) {
        Role.valueOf(userDTO.role().name());
        Users users = Users.builder()
                .userName(userDTO.userName())
                .role(userDTO.role())
                .password(passwordEncoder.encode(userDTO.password()))
                .isActive(UserStatus.ACTIVE)
                .build();
        Users usersRespone = userRepository.save(users);
        return new ResponseDTO<>("true","User created successfully",
                userDTO.builder()
                        .id(usersRespone.getId())
                        .userName(usersRespone.getUserName())
                        .role(usersRespone.getRole())
                        .build()

        );
    }
}
