package com.devops.demo.util;

import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import static com.devops.demo.util.Constants.DATE_TIME_FORMAT;
import static com.devops.demo.util.Constants.INDIA_TIME_ZONE;

@Component
public class DateTimeUtil {



    public String getLocalTime(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_TIME_FORMAT);
        return  LocalTime.now(ZoneId.of(INDIA_TIME_ZONE)).format(formatter);
    }
}
