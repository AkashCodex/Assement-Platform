package com.example.CodeSharda.controller;

import com.example.CodeSharda.dto.request.LoginRequestDto;
import com.example.CodeSharda.dto.request.UserRequestDto;
import com.example.CodeSharda.service.OTPService;
import com.example.CodeSharda.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping(path = "/user")
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    OTPService otpService;

     @PostMapping(path = "register")
     ResponseEntity<String> createUser(@RequestBody UserRequestDto userRequestDto){
          userService.createUser(userRequestDto);
         return ResponseEntity.status(HttpStatus.CREATED).body("User Created Succefully");
     }

    @PostMapping(path = "login")
    public ResponseEntity<String> loginUser(@RequestBody LoginRequestDto loginRequestDto) {
        String result = userService.loginUser(loginRequestDto);

        if ("INVALID_CREDENTIALS".equals(result)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password.");
        } else if ("ERROR".equals(result)) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An unexpected error occurred.");
        } else {
            return ResponseEntity.ok("Login successful. Token: " + result);
        }
     }

    @PostMapping("/otp/generate")
    public ResponseEntity<String> generateOtp(@RequestBody Map<String,String> req) {
        try {
            otpService.generateOtp(req.get("mobile"));
            return ResponseEntity.ok("OTP sent to " + req.get("mobile"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    @PostMapping("/otp/validate")
    public ResponseEntity<String> validateOtp(@RequestBody Map<String,String> req) {
        boolean ok = otpService.validateOtp(req.get("mobile"), req.get("otp"));
        if (ok) {
            return ResponseEntity.ok("OTP validated. You can now log in.");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid or expired OTP.");
        }
    }

}
