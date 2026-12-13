package com.devops.demo.controller;

import com.devops.demo.util.DateTimeUtil;
import lombok.RequiredArgsConstructor;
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
@RequiredArgsConstructor
public class TestController {

    private final Logger LOGGER =  LoggerFactory.getLogger(TestController.class);
    private final DateTimeUtil dateTimeUtil;


    @GetMapping(value = "/test")
    public ResponseEntity<String> test(){
        LOGGER.info("receive call at {}", dateTimeUtil.getLocalTime() );
        return ResponseEntity.ok("hello world");
    }
}
