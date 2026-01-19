package com.example.smartSpend.dtos;

import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileRequest {

    private String fullName;
    private String email;
    private String password;
    private String profileImageUrl;
}

