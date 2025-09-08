package com.example.CodeSharda.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserPojo {
    private Long id;
    private String name;
    private String email;
    private String mobile;
    private String password;
    private String userType;
}
