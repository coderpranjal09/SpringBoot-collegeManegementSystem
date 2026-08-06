package com.postgres.postgre.repository;

import com.postgres.postgre.entity.AuthProviderType;
import com.postgres.postgre.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    User findByEmail(String email);}


