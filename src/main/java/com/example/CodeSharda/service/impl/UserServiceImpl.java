package com.example.CodeSharda.service.impl;

import com.example.CodeSharda.dto.request.LoginRequestDto;
import com.example.CodeSharda.dto.request.UserRequestDto;
import com.example.CodeSharda.entity.UserEntity;
import com.example.CodeSharda.mapper.UserMapper;
import com.example.CodeSharda.repository.UserServiceRepo;
import com.example.CodeSharda.security.JwtUtil;
import com.example.CodeSharda.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    UserServiceRepo userServiceRepo;


    @Autowired
    private JwtUtil jwtUtil;


    public void createUser(UserRequestDto userRequestDto){
           //UserEntity user = userMapper.toUserEntity(userRequestDto);
           UserEntity user = new UserEntity();
           user.setName(userRequestDto.getName());
           user.setEmail(userRequestDto.getEmail());
           user.setMobile(userRequestDto.getMobile());
           user.setPassword(userRequestDto.getPassword());
           user.setUserType(userRequestDto.getUserType());
           userServiceRepo.save(user);
    }


    public String loginUser(LoginRequestDto loginRequestDto) {

        String email = loginRequestDto.getEmail();
        String password = loginRequestDto.getPassword();

        try {
            Optional<UserEntity> user = userServiceRepo.findByEmailAndPassword(email, password);

            if (user.isPresent()) {
                return jwtUtil.generateToken(email);
            } else {
                return "INVALID_CREDENTIALS";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "ERROR";
        }
    }
}
