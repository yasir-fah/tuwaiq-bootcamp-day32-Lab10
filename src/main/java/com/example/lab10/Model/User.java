package com.example.lab10.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "name can't be empty")
    @Size(min = 5, max = 20, message = "name length should be between 5-20")
    @Pattern(regexp = "^[A-Za-z]+$", message = "name only contains letters")
    @Column(columnDefinition = "varchar(20) not null")
    private String name;

    @Email(message = "email must be valid")
    @Column(columnDefinition = "varchar(100) not null unique")
    private String email;

    @NotEmpty(message = "password can't be empty")
    @Column(columnDefinition = "varchar(100) not null")
    private String password;


    @NotNull(message = "age can't be empty")
    @Min(value = 22, message = "age must be more than 21")
    @Column(columnDefinition = "int not null check(age > 21)")
    private Integer age;


    @NotEmpty(message = "role can't be empty")
    @Pattern(regexp = "^(JOB_SEEKER|EMPLOYER)$", message = "role should be:JOB_SEEKER|EMPLOYER")
    @Column(columnDefinition = "varchar(10) not null check(role='JOB_SEEKER or role='EMPLOYER')")
    private String role;
}
