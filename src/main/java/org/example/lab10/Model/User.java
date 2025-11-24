package org.example.lab10.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "name must be not empty")
    @Column(columnDefinition = "varchar(30) not null")
    private String name;

    @NotEmpty(message = "email must be not empty")
    @Email(message = "Email must be has @ ")
    @Column(columnDefinition = "varchar(30) not null ")
    private String email;

    @NotEmpty(message = "password must be not empty")
    @Column(columnDefinition = "varchar(15) not null")
    private String password;

    @NotNull(message = "age must be not empty")
    @Min(value = 21 , message = "age must be more than 21")
    @Column(columnDefinition = "int not null")
    private Integer age;

    @NotEmpty(message = "role must be not empty")
    @Pattern(regexp = "^job_seeker|employer$" , message = "role must be employer or job_seeker")
//    @Column(columnDefinition = "varchar(11) CHECK(role ='job_seeker or role='employer')")
    private String role;
}
