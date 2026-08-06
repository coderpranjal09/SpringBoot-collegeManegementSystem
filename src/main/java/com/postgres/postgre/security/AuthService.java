package com.postgres.postgre.security;

import com.postgres.postgre.dto.LoginRequestDto;
import com.postgres.postgre.dto.LoginResponseDto;
import com.postgres.postgre.dto.SignUpRequestDto;
import com.postgres.postgre.dto.SignUpResponseDto;
import com.postgres.postgre.entity.*;
import com.postgres.postgre.repository.BranchRepository;
import com.postgres.postgre.repository.CourseRepository;
import com.postgres.postgre.repository.StudentRepository;
import com.postgres.postgre.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final BranchRepository branchRepository;
    private final AuthUtil authUtil;
    private final PasswordEncoder passwordEncoder;


    // =========================
    // LOGIN
    // =========================

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                loginRequestDto.getEmail(),
                                loginRequestDto.getPassword()
                        )
                );

        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateToken(user);

        return new LoginResponseDto(
                user.getName(),
                user.getEmail(),
                token
        );
    }


    // =========================
    // SIGN UP
    // =========================

    @Transactional
    public SignUpResponseDto signIn(SignUpRequestDto signUpRequestDto) {

        // 1. Check existing user
        User existingUser =
                userRepository.findByEmail(signUpRequestDto.getEmail());

        if (existingUser != null) {
            throw new IllegalArgumentException(
                    "User with this email already exists"
            );
        }


        // 2. Find course
        Course course = courseRepository
                .findById(signUpRequestDto.getCourseId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Course not found"
                        )
                );


        // 3. Branch is optional
        Branch branch = null;

        if (signUpRequestDto.getBranchId() != null) {

            branch = branchRepository
                    .findById(signUpRequestDto.getBranchId())
                    .orElseThrow(() ->
                            new IllegalArgumentException(
                                    "Branch not found"
                            )
                    );


            // 4. Verify branch belongs to course
            if (!branch.getCourse()
                    .getId()
                    .equals(course.getId())) {

                throw new IllegalArgumentException(
                        "Selected branch does not belong to selected course"
                );
            }
        }


        // 5. Create User
        User user = User.builder()
                .name(signUpRequestDto.getName())
                .email(signUpRequestDto.getEmail())
                .password(
                        passwordEncoder.encode(
                                signUpRequestDto.getPassword()
                        )
                )
                .authProviderType(AuthProviderType.EMAIL)
                .roles(Set.of(RoleType.STUDENT))
                .build();

        user = userRepository.save(user);


        // 6. Create Student profile
        Student student = Student.builder()
                .user(user)
                .name(user.getName())
                .email(user.getEmail())
                .course(course)
                .branch(branch)
                .build();

        studentRepository.save(student);


        // 7. Return response
        return new SignUpResponseDto(
                user.getName(),
                user.getEmail()
        );
    }
}