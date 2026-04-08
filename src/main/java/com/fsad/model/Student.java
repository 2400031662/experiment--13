package com.fsad.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int studentId;
    private String name;
    private String course;
    private String year;

    // Constructor Injection using @Value
    public Student(
            @Value("201") int studentId,
            @Value("Tejaswi") String name,
            @Value("Spring Framework") String course,
            @Value("2025-26") String year) {

        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.year = year;
    }

    // Setter Injection
    @Value("Full Stack Java")
    public void setCourse(String course) {
        this.course = course;
    }

    @Value("Final Year")
    public void setYear(String year) {
        this.year = year;
    }

    public void display() {
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Course     : " + course);
        System.out.println("Year       : " + year);
    }
}
