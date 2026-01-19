package com.example.smartSpend.controller;

import com.example.smartSpend.converter.ProfileConverter;
import com.example.smartSpend.dtos.ProfileRequest;
import com.example.smartSpend.dtos.ProfileResponse;
import com.example.smartSpend.entity.Profile;
import com.example.smartSpend.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/profile"})
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @PutMapping("/register")
    public ResponseEntity<ProfileResponse> registerProfile(@RequestBody ProfileRequest profileRequest){
        Profile profile = ProfileConverter.profileRequestToProfile(profileRequest);
        ProfileResponse profileResponse = profileService.registerProfile(profile);
        return new ResponseEntity<>(profileResponse, HttpStatus.CREATED);
    }


    @GetMapping("/activate")
    public  ResponseEntity<String> activateProfile(@RequestParam("token") String token){
         return ResponseEntity.ok(profileService.activateProfile(token));
    }
}
