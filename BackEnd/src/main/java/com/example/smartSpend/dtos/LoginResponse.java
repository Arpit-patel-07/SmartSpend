package com.example.smartSpend.dtos;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@RequiredArgsConstructor
public class LoginResponse {

    private long id;
    private String jwt;
}
