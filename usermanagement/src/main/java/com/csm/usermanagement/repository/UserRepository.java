package com.csm.usermanagement.repository;

import com.csm.usermanagement.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.SplittableRandom;
import java.util.UUID;

public interface UserRepository extends JpaRepository<Users, UUID> {
    Optional<Users> findByUserName(String userName);
}
