package com.csm.usermanagement.entity;

import com.csm.usermanagement.constant.Role;
import com.csm.usermanagement.constant.UserStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class Users{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String userName;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Enumerated(EnumType.STRING)
    private UserStatus isActive;

}
