package com.example.cs113hw00;

import java.sql.Array;
import java.util.Scanner;

class Student {
    protected String name;
    protected int[] grades = new int[5];

    public Student(String name, int[] grades) {
        this.name = name;
        this.grades = grades;
    }

    public double getAverageGrades() {
        int total = 0;
        for (int grade : grades) {
            total += grade;
        }
        return total / 5.0;
    }

}
public class StudentGradesCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[5];
        double totalClassAverage = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter name for student " + (i + 1) + ": ");
            String name = sc.nextLine();
            int[] grades = new int[5];
            for (int j = 0; j < 5; j++) {
                System.out.print("Enter grade " + (j + 1) + ": ");
                grades[j] = sc.nextInt();
            }
            sc.nextLine(); // clear newline
            students[i] = new Student(name, grades);
        }

        System.out.println("\n--- Student Averages ---");
        for (Student student : students) {
            double avg = student.getAverageGrades();
            System.out.println(student.name + ": " + avg);
            totalClassAverage += avg;
        }

        System.out.println("\nClass Average: " + (totalClassAverage / 5.0));
        sc.close();
    }

}
