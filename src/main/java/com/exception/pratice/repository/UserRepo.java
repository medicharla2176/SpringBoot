package com.exception.pratice.repository;

import com.exception.pratice.entity.UserEntity;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findById(Long id);

    boolean existsByUserName(String userName);
//boolean existsByMobileNumber(String name);


}
//boolean existsByEmail(String email);
//
//boolean existsByPhone(String phone);