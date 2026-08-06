package com.postgres.postgre.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
public class LoginResponseDto {
    private String Name;
    private String email;
    private String jwt;
}
