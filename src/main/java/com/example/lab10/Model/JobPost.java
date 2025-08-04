package com.example.lab10.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "title can't be empty")
    @Size(min = 5,max = 20, message = "title must be more than 4 characters, and less than 21")
    @Column(columnDefinition = "varchar(20) not null")
    private String title;

    @NotEmpty(message ="description can't be empty" )
    @Size(min = 10, max = 300, message = "description length between 10-200")
    @Column(columnDefinition = "varchar(300) not null")
    private String description;

    @NotEmpty(message ="description can't be empty" )
    @Size(min = 5, max = 30, message = "location length between 5-30")
    @Column(columnDefinition = "varchar(30) not null")
    private String location;

    @NotNull(message = "salary can't be null")
    @PositiveOrZero(message = "salary must be positive")
    @Column(columnDefinition = "double not null")
    @Check(constraints = "salary >= 0")
    private Double salary;




//    @FutureOrPresent(message = "Posting date cannot be in the past")
    @Column(nullable = false)
    private LocalDateTime postingDate = LocalDateTime.now();


}
