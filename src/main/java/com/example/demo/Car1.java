package com.example.demo;

import org.springframework.stereotype.Component;
@Component
public class Car1 {

    private final Engine engine;

    public Car1(Engine engine) {
        this.engine = engine;
    }

}
