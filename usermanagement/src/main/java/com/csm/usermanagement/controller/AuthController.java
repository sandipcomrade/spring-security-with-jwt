package com.csm.usermanagement.controller;

import com.csm.usermanagement.model.LoginDTO;
import com.csm.usermanagement.model.LoginResponse;
import com.csm.usermanagement.model.ResponseDTO;
import com.csm.usermanagement.service.AuthService;
import com.csm.usermanagement.util.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    AuthService authService;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<ResponseDTO> login(@RequestBody LoginDTO loginDTO){
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                loginDTO.userName(),
                                loginDTO.password()
                        )
                );
        String accessToken = jwtService.generateAccessToken((UserDetails) authentication.getPrincipal());
        String refreshToken = jwtService.generateRefreshToken((UserDetails) authentication.getPrincipal());
        return ResponseEntity.ok(
                ResponseDTO.builder()
                        .status("true")
                        .msg("Login successful")
                        .data(new LoginResponse(accessToken, refreshToken))
                        .build()
        );
    }
}
