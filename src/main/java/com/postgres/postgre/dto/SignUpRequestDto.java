package com.postgres.postgre.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SignUpRequestDto {
    String name;
    String email;
    String password;
    private Long courseId;
    private Long branchId;

}
