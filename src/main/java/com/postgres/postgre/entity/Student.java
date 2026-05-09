package com.postgres.postgre.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Entity
@Table(
        name = "students",
        indexes = {
                @Index(name = "idx_student_email",columnList = "email")
        }
)

public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;
    @ManyToOne
    private Branch branch;

    public Student() {}

}