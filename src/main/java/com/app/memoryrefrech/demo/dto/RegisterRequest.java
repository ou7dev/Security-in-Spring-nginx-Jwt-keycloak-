package com.app.memoryrefrech.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
public class RegisterRequest {

    private String username;
    private String password;
    private String email;
    private String role;

}
