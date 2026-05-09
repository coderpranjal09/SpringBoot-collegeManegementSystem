package com.postgres.postgre.service;

import com.postgres.postgre.entity.Course;
import com.postgres.postgre.repository.CourseRepository;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    public CourseService(CourseRepository courseRepository){
        this.courseRepository = courseRepository;
    }
    public Course createCourse(Course course){
        return courseRepository.save(course);
    }
}
