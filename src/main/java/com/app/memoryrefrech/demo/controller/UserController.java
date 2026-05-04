package com.app.memoryrefrech.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.memoryrefrech.demo.model.User;
import com.app.memoryrefrech.demo.service.UserService;

@RestController
@RequestMapping("/admin/api/v1")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/users")
    public List<User> getUser() {
        return userService.getAllUsers();
    }
}
