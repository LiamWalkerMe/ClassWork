package com.example.cs113hw00;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    public void testGetAverageGrades() {
        int[] grades = {80, 90, 70, 85, 75};
        Student student = new Student("Liam", grades);
        double expected = 80.0;
        assertEquals(expected, student.getAverageGrades(), 0.01);
    }


}