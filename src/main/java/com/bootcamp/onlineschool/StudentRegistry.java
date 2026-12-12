package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import com.bootcamp.onlineschool.exception.DuplicateEnrollmentException;
import com.bootcamp.onlineschool.exception.StudentNotFoundException;
import com.bootcamp.onlineschool.model.Course;
import java.util.*;
import java.util.stream.Collectors;

/**
 * StudentRegistry class demonstrating:
 * - Collections (ArrayList, HashMap)
 * - Iteration (for-each, Iterator)
 * - Streams API
 * - Lambda expressions
 * - Sorting
 */
public class StudentRegistry {
    private List<Student> students;
    private Map<String, Student> studentMap;
    private Map<String, List<Course>> enrollments;

    public StudentRegistry() {
        this.students = new ArrayList<>();
        this.studentMap = new HashMap<>();
        this.enrollments = new HashMap<>();
    }

    /**
     * Add a student to the registry
     */
    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (!student.isValidEmail()) {
            throw new IllegalArgumentException("Invalid email format");
        }
        students.add(student);
        studentMap.put(student.getStudentId(), student);
        enrollments.putIfAbsent(student.getStudentId(), new ArrayList<>());
    }

    /**
     * Remove a student by ID
     */
    public boolean removeStudent(String studentId) {
        Student student = studentMap.remove(studentId);
        if (student != null) {
            students.remove(student);
            enrollments.remove(studentId);
            return true;
        }
        return false;
    }

    /**
     * Enroll a student in a course
     */
    public void enrollStudentInCourse(String studentId, Course course) {
        if (studentId == null || studentId.isBlank()) {
            throw new IllegalArgumentException("Student ID cannot be null or blank");
        }
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        String trimmedId = studentId.trim();
        if (!studentMap.containsKey(trimmedId)) {
            throw new StudentNotFoundException("Student not found with ID: " + trimmedId);
        }

        List<Course> studentCourses = enrollments.computeIfAbsent(trimmedId, k -> new ArrayList<>());
        boolean alreadyEnrolled = studentCourses.stream()
                .anyMatch(c -> c.getCourseId().equals(course.getCourseId()));
        if (alreadyEnrolled) {
            throw new DuplicateEnrollmentException(
                    "Student " + trimmedId + " is already enrolled in course " + course.getCourseId());
        }
        studentCourses.add(course);
    }

    /**
     * Unenroll a student from a course by course ID
     */
    public boolean unenrollStudentFromCourse(String studentId, String courseId) {
        List<Course> studentCourses = enrollments.get(studentId);
        if (studentCourses == null || courseId == null) {
            return false;
        }
        return studentCourses.removeIf(c -> c.getCourseId().equals(courseId));
    }

    /**
     * Get all courses a student is enrolled in
     */
    public List<Course> getEnrolledCourses(String studentId) {
        List<Course> studentCourses = enrollments.get(studentId);
        if (studentCourses == null) {
            return Collections.emptyList();
        }
        return new ArrayList<>(studentCourses);
    }

    /**
     * Get all students enrolled in a specific course
     */
    public List<Student> getStudentsInCourse(String courseId) {
        if (courseId == null || courseId.isBlank()) {
            return Collections.emptyList();
        }
        return students.stream()
                .filter(s -> getEnrolledCourses(s.getStudentId()).stream()
                        .anyMatch(c -> c.getCourseId().equals(courseId)))
                .collect(Collectors.toList());
    }

    /**
     * Find a student by ID
     */
    public Student findStudentById(String studentId) {
        return studentMap.get(studentId);
    }

    /**
     * Find students by name (partial match)
     */
    public List<Student> findStudentsByName(String name) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Get all students sorted by name
     */
    public List<Student> getAllStudentsSortedByName() {
        return students.stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());
    }

    /**
     * Get all students sorted by GPA (descending)
     */
    public List<Student> getAllStudentsSortedByGpa() {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Get students with GPA above threshold
     */
    public List<Student> getStudentsWithHighGpa(double threshold) {
        return students.stream()
                .filter(s -> s.getGpa() >= threshold)
                .collect(Collectors.toList());
    }

    /**
     * Display all students
     */
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in registry");
            return;
        }
        students.forEach(System.out::println);
    }

    /**
     * Get total number of students
     */
    public int getStudentCount() {
        return students.size();
    }

    /**
     * Get average GPA
     */
    public double getAverageGpa() {
        if (students.isEmpty()) {
            return 0.0;
        }
        return students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);
    }

    /**
     * Clear all students
     */
    public void clear() {
        students.clear();
        studentMap.clear();
        enrollments.clear();
    }

    public List<Student> searchStudents(String nameContains, Double minGpa, Double maxGpa, String emailDomain) {
        if (minGpa != null && maxGpa != null && minGpa > maxGpa) {
            throw new IllegalArgumentException("minGpa cannot be greater than maxGpa");
        }

        String normalizedName = (nameContains == null || nameContains.isBlank())
                ? null
                : nameContains.trim().toLowerCase();

        String normalizedDomain = (emailDomain == null || emailDomain.isBlank())
                ? null
                : emailDomain.trim().toLowerCase();
        if (normalizedDomain != null && !normalizedDomain.startsWith("@")) {
            normalizedDomain = "@" + normalizedDomain;
        }

        final String finalDomain = normalizedDomain;

        return students.stream()
                .filter(Objects::nonNull)
                .filter(s -> normalizedName == null
                        || (s.getName() != null && s.getName().toLowerCase().contains(normalizedName)))
                .filter(s -> minGpa == null || s.getGpa() >= minGpa)
                .filter(s -> maxGpa == null || s.getGpa() <= maxGpa)
                .filter(s -> finalDomain == null
                        || (s.getEmail() != null && s.getEmail().toLowerCase().endsWith(finalDomain)))
                .toList();
    }
}
