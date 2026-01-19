package com.example.smartSpend.converter;

import com.example.smartSpend.dtos.ProfileRequest;
import com.example.smartSpend.dtos.ProfileResponse;
import com.example.smartSpend.entity.Profile;
import com.example.smartSpend.security.SecurityConfig;
import org.springframework.beans.factory.annotation.Autowired;

public class ProfileConverter {

    public static Profile profileRequestToProfile(ProfileRequest profileRequest){

        return Profile.builder()
                .fullName(profileRequest.getFullName())
                .email(profileRequest.getEmail())
                .password(profileRequest.getPassword())
                .profileImageUrl(profileRequest.getProfileImageUrl())
                .build();
    }

    public static ProfileResponse profileToProfileResponse(Profile profile){

        return ProfileResponse.builder()
                .id(profile.getId())
                .activationToken(profile.getActivationToken())
                .createdAt(profile.getCreatedAt())
                .updatedAt(profile.getUpdatedAt())
                .fullName(profile.getFullName())
                .email(profile.getEmail())
                .profileImageUrl(profile.getProfileImageUrl())
                .build();
    }
}
