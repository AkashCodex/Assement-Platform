package com.example.CodeSharda.controller;

import com.example.CodeSharda.dto.request.TestRequestDto;
import com.example.CodeSharda.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/trainer")
public class TrainerController {
       @Autowired
       TestService testService;

       @PostMapping("/createtest/{test_id}")
       void createTest(@RequestBody TestRequestDto testRequestDto){


       }



}
