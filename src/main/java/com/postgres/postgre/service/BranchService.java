package com.postgres.postgre.service;

import com.postgres.postgre.dto.StudentDto;
import com.postgres.postgre.entity.Branch;
import com.postgres.postgre.entity.Course;
import com.postgres.postgre.entity.Student;
import com.postgres.postgre.repository.BranchRepository;
import com.postgres.postgre.repository.CourseRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BranchService {

    private final BranchRepository branchRepository;
    private final CourseRepository courseRepository;
    private final ModelMapper modelMapper;

    public BranchService(BranchRepository branchRepository, CourseRepository courseRepository, ModelMapper modelMapper){
        this.branchRepository = branchRepository;
        this.courseRepository = courseRepository;
        this.modelMapper = modelMapper;
    }

    //add branch

    public Branch createBranch(Branch branch,Long courseId){
        Course course = courseRepository.findById(courseId).orElseThrow();
        branch.setCourse(course);
        return branchRepository.save(branch);
    }

    // get students by Branch

    public List<StudentDto> getStudentByBranch(Long id){
        Branch branch = branchRepository.findById(id).orElseThrow(()->new RuntimeException("Branch not Found"));
        List<Student> students = branch.getStudents();
        List<StudentDto> studentDtoList = students.stream().map(student->modelMapper.map(student,StudentDto.class)).toList();
        return studentDtoList;
    }
}
