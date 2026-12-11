package com.bootcamp.onlineschool;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.OptionalDouble;

import com.bootcamp.onlineschool.exception.InvalidGradeException;

/**
 * GradeBook class for tracking student grades across courses.
 */
public class GradeBook {
    // studentId -> (courseId -> grade)
    private final Map<String, Map<String, Double>> gradesByStudent;

    public GradeBook() {
        this.gradesByStudent = new HashMap<>();
    }

    /**
     * Record or update a student's grade (0.0 to 100.0) for a course.
     */
    public void addGrade(String studentId, String courseId, double grade) {
        validateNonBlank(studentId, "Student ID");
        validateNonBlank(courseId, "Course ID");
        if (grade < 0.0 || grade > 100.0) {
            throw new InvalidGradeException("Grade must be between 0.0 and 100.0");
        }

        gradesByStudent
                .computeIfAbsent(studentId.trim(), k -> new HashMap<>())
                .put(courseId.trim(), grade);
    }

    /**
     * Get a student's grade for a specific course, if recorded.
     */
    public Double getGrade(String studentId, String courseId) {
        if (studentId == null || courseId == null) {
            return null;
        }
        Map<String, Double> studentGrades = gradesByStudent.get(studentId.trim());
        if (studentGrades == null) {
            return null;
        }
        return studentGrades.get(courseId.trim());
    }

    /**
     * Get an unmodifiable view of all course grades for a student.
     */
    public Map<String, Double> getStudentGrades(String studentId) {
        if (studentId == null) {
            return Collections.emptyMap();
        }
        Map<String, Double> studentGrades = gradesByStudent.get(studentId.trim());
        if (studentGrades == null) {
            return Collections.emptyMap();
        }
        return Collections.unmodifiableMap(studentGrades);
    }

    /**
     * Calculate the average grade for a student across all recorded courses.
     */
    public double getStudentAverage(String studentId) {
        Map<String, Double> studentGrades = getStudentGrades(studentId);
        if (studentGrades.isEmpty()) {
            return 0.0;
        }
        OptionalDouble avg = studentGrades.values().stream()
                .mapToDouble(Double::doubleValue)
                .average();
        return avg.orElse(0.0);
    }

    /**
     * Calculate the average grade for a specific course across all students.
     */
    public double getCourseAverage(String courseId) {
        if (courseId == null || courseId.isBlank()) {
            return 0.0;
        }
        String trimmedCourseId = courseId.trim();
        OptionalDouble avg = gradesByStudent.values().stream()
                .filter(map -> map.containsKey(trimmedCourseId))
                .mapToDouble(map -> map.get(trimmedCourseId))
                .average();
        return avg.orElse(0.0);
    }

    /**
     * Remove a specific course grade for a student.
     */
    public boolean removeGrade(String studentId, String courseId) {
        if (studentId == null || courseId == null) {
            return false;
        }
        Map<String, Double> studentGrades = gradesByStudent.get(studentId.trim());
        if (studentGrades == null) {
            return false;
        }
        Double removed = studentGrades.remove(courseId.trim());
        if (studentGrades.isEmpty()) {
            gradesByStudent.remove(studentId.trim());
        }
        return removed != null;
    }

    /**
     * Clear all grades from the gradebook.
     */
    public void clear() {
        gradesByStudent.clear();
    }

    private void validateNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or blank");
        }
    }
}