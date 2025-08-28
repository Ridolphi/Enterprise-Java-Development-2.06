package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.Map;

public class StudentTest {

    @Test
    public void testStudentCreation() {
        Student student = new Student("Test Student", 85);
        assertEquals("Test Student", student.getName());
        assertEquals(85, student.getGrade());
    }

    @Test
    public void testGradeValidation() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Student("Invalid", 105);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Student("Invalid", -5);
        });
    }

    @Test
    public void testIncreaseGrades() {
        Map<String, Student> students = new HashMap<>();
        students.put("Test1", new Student("Test1", 50));
        students.put("Test2", new Student("Test2", 90));
        students.put("Test3", new Student("Test3", 100));

        Map<String, Student> updated = Main.increaseGrades(students);

        assertEquals(55, updated.get("Test1").getGrade()); // 50 + 10% = 55
        assertEquals(99, updated.get("Test2").getGrade()); // 90 + 10% = 99 (not 100!)
        assertEquals(100, updated.get("Test3").getGrade()); // Should remain 100 (max)
    }
}