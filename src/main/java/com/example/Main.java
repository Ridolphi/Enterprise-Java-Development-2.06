package com.example;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static Map<String, Student> increaseGrades(Map<String, Student> studentsMap) {
        Map<String, Student> updatedMap = new HashMap<>();

        for (Map.Entry<String, Student> entry : studentsMap.entrySet()) {
            Student student = entry.getValue();
            int currentGrade = student.getGrade();
            int newGrade = (int) Math.min(100, currentGrade * 1.10); // Increase by 10%, max 100

            Student updatedStudent = new Student(student.getName(), newGrade);
            updatedMap.put(entry.getKey(), updatedStudent);
        }

        return updatedMap;
    }

    public static void main(String[] args) {
        // Create 4 students for classmates
        Map<String, Student> students = new HashMap<>();

        students.put("Ana Silva", new Student("Ana Silva", 85));
        students.put("Carlos Oliveira", new Student("Carlos Oliveira", 92));
        students.put("Maria Santos", new Student("Maria Santos", 78));
        students.put("João Pereira", new Student("João Pereira", 88));

        System.out.println("Original grades:");
        students.forEach((name, student) ->
                System.out.println(name + ": " + student.getGrade()));

        // Increase grades by 10%
        Map<String, Student> updatedStudents = increaseGrades(students);

        System.out.println("\nGrades after 10% increase:");
        updatedStudents.forEach((name, student) ->
                System.out.println(name + ": " + student.getGrade()));
    }
}