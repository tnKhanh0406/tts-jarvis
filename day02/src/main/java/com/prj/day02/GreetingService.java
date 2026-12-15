package com.prj.day02;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    @Value("${app.greeting-prefix}") String greetingPrefix;

    public String greet(String name) {
        return greetingPrefix + " " + name + "!";
    }
}
