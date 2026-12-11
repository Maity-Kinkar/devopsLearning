package com.devops.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping
public class TestController {

    private final Logger LOGGER =  LoggerFactory.getLogger(TestController.class);
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    @GetMapping(value = "/test")
    public ResponseEntity<String> test(){
        LOGGER.info("receive call at {}",  LocalTime.now(ZoneId.of("Asia/Kolkata")).format(formatter));
        return ResponseEntity.ok("hello world");
    }
}
