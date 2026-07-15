package com.zerofuku.auth.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zerofuku.auth.demo.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity,String> {
    public UserEntity findByEmail(String email);
}
