package com.klu.autowire;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 101;
    private String name = "Madhuri";
    private String gender = "Female";

    @Autowired   // 🔥 Dependency Injection
    private Certification certification;

    public void display() {
        System.out.println("Student Details:");
        System.out.println(id + " " + name + " " + gender);

        System.out.println("Certification Details:");
        System.out.println(certification.getDetails());
    }
}