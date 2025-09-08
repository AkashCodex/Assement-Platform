package com.example.CodeSharda.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // or AUTO/UUID, etc.
    private Long id;
    private String name;
    private String email;
    private String mobile;
    private String password;
    private String userType;

    @Column(nullable = false)
    private boolean verified = false;
}
