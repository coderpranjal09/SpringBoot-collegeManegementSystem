package com.postgres.postgre.dto;

import com.postgres.postgre.entity.Branch;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentDto {

    private Long Id;
    private String name;
    private String email;
    private Branch branch;
    private Long branchId;
    public StudentDto() {

    }
}
