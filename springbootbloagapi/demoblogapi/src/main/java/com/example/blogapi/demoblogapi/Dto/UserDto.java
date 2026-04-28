package com.example.blogapi.demoblogapi.Dto;

import java.util.List;

import com.example.blogapi.demoblogapi.model.Post;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {


    private Long id;
    @NotBlank(message="name should not be blank")
    private String name;
    @Email
    @NotBlank(message = "email should not be blank")
    private String emailId;
    

}
