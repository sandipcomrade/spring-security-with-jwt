package com.csm.usermanagement.configs;

import com.csm.usermanagement.entity.Users;
import com.csm.usermanagement.execption.ResourceNotFoundException;
import com.csm.usermanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user= userRepository.findByUserName(username)
                .orElseThrow(()->new ResourceNotFoundException("User Not found"));
        System.out.println(user.toString());
        return User.builder()
                .username(user.getUserName())
                .password(user.getPassword())
                .authorities(user.getRole().name())
                .build();
    }
}
