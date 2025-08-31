package com.nanohard.RESTAPIs.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddNewStudentRequestDTO {

    @Length(min = 3, max = 30, message = "Length should be a minimum of 3 character and less than 30 characters")
    private String name;

    @Email
    @NotBlank(message = "Email is Required")
    private String email;

    private int standard;
    private char section;
}
