package com.postgres.postgre.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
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
    private Long id;

    @OneToOne
    @MapsId
    private User user;
    private String name;

    private String email;
    @ManyToOne

    private Branch branch;

    @ManyToOne(optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;
    public Student() {}

}