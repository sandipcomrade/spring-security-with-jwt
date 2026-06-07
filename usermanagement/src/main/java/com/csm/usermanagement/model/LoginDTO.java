package com.csm.usermanagement.model;

import lombok.Builder;

@Builder
public record LoginDTO(String userName,String password) {
}
