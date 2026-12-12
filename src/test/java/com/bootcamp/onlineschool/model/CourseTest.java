package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    @Test
    void createCourse_validFields_succeeds() {
        Course course = new Course("CS101", "Intro to Java", 3);

        assertEquals("CS101", course.getCourseId());
        assertEquals("Intro to Java", course.getCourseName());
        assertEquals(3, course.getCredits());
    }

    @Test
    void createCourse_invalidCredits_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Course("CS101", "Intro to Java", 0));
        assertThrows(IllegalArgumentException.class, () -> new Course("CS101", "Intro to Java", -2));
    }

    @Test
    void createCourse_blankIdOrTitle_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Course("  ", "Intro to Java", 3));
        assertThrows(IllegalArgumentException.class, () -> new Course("CS101", "", 3));
    }

    @Test
    void equalsAndHashCode_sameFields_areEqual() {
        Course first = new Course("CS101", "Java Basics", 3);
        Course second = new Course("CS101", "Java Basics", 3);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }
}