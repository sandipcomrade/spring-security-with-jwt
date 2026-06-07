package com.csm.usermanagement.model;

import lombok.Builder;

@Builder
public record ResponseDTO<T>(String status,String msg,T data) {
}
