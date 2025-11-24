package org.example.lab10.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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

    @NotEmpty(message = "title must be not empty")
    @Size(min = 4 , message = "title must be more than 4 ")
    @Column(columnDefinition = "varchar(30) not null")
    private String title;

    @NotEmpty(message = "description must be not empty")
    @Column(columnDefinition = "varchar(35) not null")
    private String description;

    @NotEmpty(message = "location must be not empty")
    @Column(columnDefinition = "varchar(10) not null ")
    private String location;


    @NotNull(message = "salary must be not null")
    @Min(value = 0 ,message = "salary must be positive number")
    @Column(columnDefinition = "int not null")
    private Integer salary;

    @NotNull(message = "posting date must be not empty")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate postingData;

}
