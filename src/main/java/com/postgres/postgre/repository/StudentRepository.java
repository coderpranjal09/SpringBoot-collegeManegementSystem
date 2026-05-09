package com.postgres.postgre.repository;

import com.postgres.postgre.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepository extends JpaRepository<Student,Long> {
    boolean existsByEmail(String email);
    Student getByEmail(String email);
}
