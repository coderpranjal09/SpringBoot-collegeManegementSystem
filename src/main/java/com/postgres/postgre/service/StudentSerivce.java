package com.postgres.postgre.service;

import com.postgres.postgre.dto.StudentDto;
import com.postgres.postgre.entity.Branch;
import com.postgres.postgre.entity.Response;
import com.postgres.postgre.entity.Student;
import com.postgres.postgre.repository.BranchRepository;
import com.postgres.postgre.repository.StudentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
@Service
public class StudentSerivce {
   private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;
    private final BranchRepository branchRepository;

    public StudentSerivce (StudentRepository studentRepository, ModelMapper modelMapper,BranchRepository branchRepository){
       this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
        this.branchRepository=branchRepository;

    }

   public List<Student>getAll(){
       return studentRepository.findAll();
   }

   public Student getById(Long id){
       return studentRepository.findById(id).orElse(null);
   }

   //register student
   public Student createStudent(StudentDto studentDto){
        if(studentRepository.existsByEmail(studentDto.getEmail())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Email id Already registered With another user");
        }
       Branch branch = branchRepository.findById(studentDto.getBranchId()).orElseThrow();
        Student student = new Student();
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setBranch(branch);

        return studentRepository.save(student);
   }

  public Response deleteStudent(long id){
       Student student = studentRepository.findById(id).orElse(null);
      if(student!=null){
          studentRepository.delete(student);
          return new Response(true,"student is deleted");
      }
      else {
          return new Response(false,"unable to delete student");
      }
  }

  public List<StudentDto> getAllnames(){
       List<Student> students = studentRepository.findAll();
       List<StudentDto> studentDto = students.stream().map(student -> modelMapper.map(student, StudentDto.class)).toList();
       return studentDto;
  }

  public StudentDto findByEmail(String email){
         Student student =studentRepository.getByEmail(email);

         return modelMapper.map(student,StudentDto.class);
  }
}
