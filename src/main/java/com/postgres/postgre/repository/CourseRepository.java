package com.postgres.postgre.repository;

import com.postgres.postgre.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course,Long> {
}
