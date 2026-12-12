package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;

/**
 * Lab 1: Java Fundamentals
 * 
 * This is a simple Java application demonstrating core Java concepts:
 * - Classes and Objects
 * - Encapsulation
 * - Collections
 * - String manipulation
 * - Basic algorithms
 */
public class OnlineSchoolApplication {

    public static void main(String[] args) {
        System.out.println("=== Online School - Lab 1: Java Fundamentals ===\n");

        // Example: Create and display students
        StudentRegistry registry = new StudentRegistry();

        // Add some students
        Student student1 = new Student("STU001", "Alice Johnson", "alice@school.edu");
        Student student2 = new Student("STU002", "Bob Smith", "bob@school.edu");
        Student student3 = new Student("STU003", "Charlie Brown", "charlie@school.edu");

        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        // Display all students
        System.out.println("All Students:");
        registry.displayAllStudents();

        // Search for a student
        System.out.println("\nSearching for student with ID 'STU002':");
        Student found = registry.findStudentById("STU002");
        if (found != null) {
            System.out.println("Found: " + found);
        }

        // Count students
        System.out.println("\nTotal students: " + registry.getStudentCount());

        System.out.println("\nMulti-Criteria Search Demo");

        // Search by student name or email or minGpa
        var highGpaSchoolStudents = registry.searchStudents(
                "a", // nameContains
                3.0, // minGpa
                4.0, // maxGpa
                "@school.edu" // emailDomain
        );
        System.out.println("Matching students (name contains 'a', GPA 3.0-4.0, @school.edu):");
        highGpaSchoolStudents.forEach(System.out::println);

        // Search with ignore the null criteria
        var allViaSearch = registry.searchStudents(null, null, null, null);
        System.out.println("Total students returned when all criteria are null: " + allViaSearch.size());
    }
}
