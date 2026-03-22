package com.klu.autowire;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 1;
    private String name = "Java Full Stack";
    private String dateOfCompletion = "2026";

    public String getDetails() {
        return id + " " + name + " " + dateOfCompletion;
    }
}