package com.devops.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping
public class TestController {

    private final Logger LOGGER =  LoggerFactory.getLogger(TestController.class);

    @GetMapping(value = "/test")
    public ResponseEntity<String> test(){
        LOGGER.info("receive call at {}",  LocalDateTime.now());
        return ResponseEntity.ok("hello world");
    }
}
