package com.devops.demo.controller;

import com.devops.demo.entity.Users;
import com.devops.demo.services.UserService;
import com.devops.demo.util.DateTimeUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/user")
@RequiredArgsConstructor
public class UserController {

    private final Logger LOGGER =  LoggerFactory.getLogger(UserController.class);
    private final DateTimeUtil dateTimeUtil;
    private final UserService userService;




    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody Users users){

        userService.createUser(users);
        return ResponseEntity.ok("users created");
    }
}
