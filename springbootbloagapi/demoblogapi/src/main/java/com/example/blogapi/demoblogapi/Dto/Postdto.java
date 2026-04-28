package com.example.blogapi.demoblogapi.Dto;

import com.example.blogapi.demoblogapi.model.User;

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
public class Postdto {


    private Long id;
    @NotBlank(message = "title should be present")
    private String title;
    @NotBlank(message = "cpntent should not be blank add some content")
    private String content;
    @NotNull(message = "User id is mandatory ok")
    private Long Userid;
    private String userName;
    
}
