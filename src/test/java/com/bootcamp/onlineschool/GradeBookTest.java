package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.exception.InvalidGradeException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GradeBookTest {

    private GradeBook gradeBook;

    @BeforeEach
    void setUp() {
        gradeBook = new GradeBook();
    }

    @Test
    void addGrade_validRange_storesAndComputesAverages() {
        gradeBook.addGrade("STU001", "CS101", 80.0);
        gradeBook.addGrade("STU001", "CS102", 90.0);
        gradeBook.addGrade("STU002", "CS101", 100.0);

        assertEquals(80.0, gradeBook.getGrade("STU001", "CS101"));
        assertEquals(85.0, gradeBook.getStudentAverage("STU001"), 1e-6);
        assertEquals(90.0, gradeBook.getCourseAverage("CS101"), 1e-6);
    }

    @Test
    void addGrade_outOfRange_throwsInvalidGradeException() {
        assertThrows(InvalidGradeException.class, () -> gradeBook.addGrade("STU001", "CS101", -0.1));
        assertThrows(InvalidGradeException.class, () -> gradeBook.addGrade("STU001", "CS101", 100.1));
    }

    @Test
    void removeGrade_existingEntry_removesAndReturnsTrue() {
        gradeBook.addGrade("STU001", "CS101", 75.0);

        assertTrue(gradeBook.removeGrade("STU001", "CS101"));
        assertNull(gradeBook.getGrade("STU001", "CS101"));
        assertEquals(0.0, gradeBook.getStudentAverage("STU001"), 1e-6);
    }
}