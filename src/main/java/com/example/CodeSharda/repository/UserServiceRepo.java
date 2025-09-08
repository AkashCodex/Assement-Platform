package com.example.CodeSharda.repository;

import com.example.CodeSharda.entity.UserEntity;
import org.mapstruct.control.MappingControl;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserServiceRepo extends JpaRepository<UserEntity,Long> {
      Optional<UserEntity> findByEmailAndPassword(String email, String password);
      Optional<UserEntity> findByMobile(String mobile);
}
