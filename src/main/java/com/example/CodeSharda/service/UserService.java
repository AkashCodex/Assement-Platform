package com.example.CodeSharda.service;
import com.example.CodeSharda.dto.request.LoginRequestDto;
import com.example.CodeSharda.dto.request.UserRequestDto;


public interface UserService {
    void createUser(UserRequestDto userRequestDto);
    String loginUser(LoginRequestDto loginRequestDto);
}
