package com.example.smartSpend.service;

import com.example.smartSpend.Enum.ActiveStatus;
import com.example.smartSpend.converter.ProfileConverter;
import com.example.smartSpend.dtos.ProfileRequest;
import com.example.smartSpend.dtos.ProfileResponse;
import com.example.smartSpend.entity.Profile;
import com.example.smartSpend.repository.ProfileRepository;
import com.example.smartSpend.security.SecurityConfig;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProfileService {

    @Autowired
    private  ProfileRepository profileRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private SecurityConfig securityConfig;

    public ProfileResponse registerProfile(Profile profile){
        profile.setCreatedAt(LocalDateTime.now());
        profile.setUpdatedAt(LocalDateTime.now());
        profile.setActivationToken(UUID.randomUUID().toString());
        profile.setActiveStatus(ActiveStatus.INACTIVE);
        profile.setPassword(securityConfig.passwordEncoder().encode(profile.getPassword()));
        Profile savedProfile = profileRepository.save(profile);

        String activationLink = "http://localhost:8080/api/profile/activate?token=" + profile.getActivationToken();
        String to = profile.getEmail();
        String subject = "Please Activate Your Account";
        String body = "Activate your account by clicking this link: " + activationLink;
        emailService.sendEmail(to,subject,body);

        return ProfileConverter.profileToProfileResponse(savedProfile);
    }

    public String activateProfile(String token){
        Optional<Profile>  profile = profileRepository.findByActivationToken(token);

        if(profile.isPresent()){
            profile.get().setActiveStatus(ActiveStatus.ACTIVE);
            profileRepository.save(profile.get());
            return  "Profile activated successfully !";
        }else{
            return "InVailed Profile Token !";
        }
    }

    public Profile getCurrentProfile(){
         Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
         String email = authentication.getName();
         Optional<Profile> profile = profileRepository.findByEmail(email);
         return profile.get();
    }

    public boolean isAccountActive(String email){
        Profile profile = profileRepository.findByEmail(email).get();
        if(profile.getActiveStatus() == ActiveStatus.INACTIVE){ return false;}
        return  true;
    }

    public ProfileResponse getPublicProfile(String email){
        Profile profile = null;

        if(email == null)
            profile = getCurrentProfile();
        else
            profile = profileRepository.findByEmail(email)
                    .orElseThrow(()->new UsernameNotFoundException("profile not found"));

        return ProfileConverter.profileToProfileResponse(profile);
    }
}
