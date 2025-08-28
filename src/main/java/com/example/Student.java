package com.example;

public class Student {
    private String name;
    private int grade; // 0-100

    public Student(String name, int grade) {
        this.name = name;
        setGrade(grade); // Use setter for validation
    }

    public void setGrade(int grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', grade=" + grade + "}";
    }
}