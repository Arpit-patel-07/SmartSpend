package com.example.smartSpend.dtos;

import lombok.*;

import java.time.LocalDate;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FilterRequest {

    private  LocalDate startDate;
    private LocalDate endDate;
    private String keyword;
    private String sort;
}
