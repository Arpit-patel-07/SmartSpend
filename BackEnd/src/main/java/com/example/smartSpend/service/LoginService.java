package com.example.smartSpend.service;

import com.example.smartSpend.dtos.LoginRequest;
import com.example.smartSpend.dtos.LoginResponse;
import com.example.smartSpend.dtos.ProfileRequest;
import com.example.smartSpend.entity.Profile;
import com.example.smartSpend.utils.authUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private authUtil authutil;


    public LoginResponse login(LoginRequest loginRequest){

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(),loginRequest.getPassword()));
        System.out.println(authentication);
        Profile profile = (Profile) authentication.getPrincipal();

        String token = null;
        if (profile != null) {
            token = authutil.generateAccessToken(profile);
        }

        return new LoginResponse(profile.getId(),token);
    }
}

