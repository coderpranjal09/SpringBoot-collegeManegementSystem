package com.postgres.postgre.controller;

import com.postgres.postgre.dto.StudentDto;
import com.postgres.postgre.entity.Response;
import com.postgres.postgre.entity.Student;
import com.postgres.postgre.entity.User;
import com.postgres.postgre.service.StudentSerivce;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentSerivce studentSerivce;

    public StudentController(StudentSerivce studentSerivce){
        this.studentSerivce = studentSerivce;
    }

    @GetMapping("/allStudents")
    public List<Student> getStudents(){
        return studentSerivce.getAll();
    };


    @GetMapping("/myProfile")
    public ResponseEntity<Student> getByid(){
        User user =(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return  ResponseEntity.ok(studentSerivce.getById(user.getId()));
    }



    @PostMapping("/createStudent")
    public ResponseEntity<Student> createStudent(@RequestBody StudentDto studentDto){
        return ResponseEntity.ok(studentSerivce.createStudent(studentDto));
    }

    @DeleteMapping("/deleteStudent/{id}")
    public Response deleteStudent(@PathVariable long id){
        return studentSerivce.deleteStudent(id);
    }

    @GetMapping("/getallNames")
    public List<StudentDto>getAllNames(){
        return studentSerivce.getAllnames();
    }

    @GetMapping("/findByMail/{email}")
    public StudentDto findbyEmail(@PathVariable String email){
        return studentSerivce.findByEmail(email);
    }


}
