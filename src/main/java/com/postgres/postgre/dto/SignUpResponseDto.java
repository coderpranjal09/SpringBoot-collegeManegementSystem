package com.postgres.postgre.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SignUpResponseDto {
    String name;
    String email;
}
