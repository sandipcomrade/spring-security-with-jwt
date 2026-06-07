package com.csm.usermanagement.model;

import com.csm.usermanagement.constant.Role;
import lombok.Builder;

import java.util.UUID;


@Builder
public record UserDTO(UUID id, String userName, String password, Role role) {
}
