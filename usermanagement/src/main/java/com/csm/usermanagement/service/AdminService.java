package com.csm.usermanagement.service;

import com.csm.usermanagement.model.ResponseDTO;
import com.csm.usermanagement.model.UserDTO;

public interface AdminService {

   public ResponseDTO<UserDTO> addUser(UserDTO userDTO);
}
