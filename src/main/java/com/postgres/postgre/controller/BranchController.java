package com.postgres.postgre.controller;

import com.postgres.postgre.dto.StudentDto;
import com.postgres.postgre.entity.Branch;
import com.postgres.postgre.service.BranchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/branches")
public class BranchController {

    private final BranchService branchService;

    public BranchController(BranchService branchService) {
        this.branchService = branchService;
    }

    @PostMapping("/createBranch/{courseId}")
    public Branch createBranch(@RequestBody Branch branch, @PathVariable  Long courseId){
        return branchService.createBranch(branch,courseId);
    }

    @GetMapping("/{id}/students")

    public List<StudentDto> getStudentsByBranch(@PathVariable Long id){
        return branchService.getStudentByBranch(id);
    }
}
