package com.bootcamp.onlineschool.model;

import java.util.Objects;
import java.util.Comparator;

/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student implements Comparable<Student> {
    private String studentId;
    private String name;
    private String email;
    private double gpa;

    // Constructor with required fields
    public Student(String studentId, String name, String email) {
        setStudentId(studentId);
        this.name = name;
        this.email = email;
        this.gpa = 0.0;
    }

    // Constructor with all fields
    public Student(String studentId, String name, String email, double gpa) {
        setStudentId(studentId);
        this.name = name;
        this.email = email;
        setGpa(gpa);
    }

    // Getters and Setters
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        if (studentId == null || !studentId.startsWith("STU")) {
            throw new IllegalArgumentException("Student ID must start with \"STU\"");
        }
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
    }

    // Validate email format
    public boolean isValidEmail() {
        return email != null && email.contains("@") && email.contains(".");
    }

    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', gpa=%.2f}",
                studentId, name, email, gpa);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Student student = (Student) o;
        return Objects.equals(studentId, student.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    @Override
    public int compareTo(Student other) {
        if (other == null) {
            return 1;
        }
        if (this.studentId == null && other.studentId == null) {
            return 0;
        }
        if (this.studentId == null) {
            return -1;
        }
        if (other.studentId == null) {
            return 1;
        }
        return this.studentId.compareTo(other.studentId);
    }

    public static Comparator<Student> byName() {
        return Comparator.comparing(
                Student::getName,
                Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
    }
}
