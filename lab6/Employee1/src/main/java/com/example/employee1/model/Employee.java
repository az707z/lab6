package com.example.employee1.model;


import ch.qos.logback.core.joran.spi.NoAutoStart;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import tools.jackson.databind.ext.javatime.deser.key.ZonedDateTimeKeyDeserializer;

import java.time.LocalDate;


@Data
@AllArgsConstructor
public class Employee {

    @NotEmpty
    @Size(min = 2)
    private String id;
    @NotEmpty
    @Size(min = 4)
    @Pattern(regexp = "[a-zA-Z]+$")
    private String name;
    @Email
    private String email;
    @Size(min = 10 , max = 10)
    @Pattern(regexp = "^05[0-9]{8}$")
    private String phoneNumber;
    @NotNull
    @Min(25)
    private int age;
    @NotEmpty
    private String position;
    private boolean onLeave;
    @PastOrPresent
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate hireDate;
    @NotNull
    @PositiveOrZero
    private int annualLeave;
}