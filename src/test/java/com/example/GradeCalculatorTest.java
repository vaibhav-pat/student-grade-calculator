package com.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class GradeCalculatorTest {

    @Test
    void testCalculateAverage() {
        int[] marks = {80, 90, 100};
        assertEquals(90.0, GradeCalculator.calculateAverage(marks));
    }

    @Test
    void testCalculateAverageWithInvalidMarks() {
        int[] marks = {50, -10, 70};
        assertThrows(IllegalArgumentException.class, () -> GradeCalculator.calculateAverage(marks));
    }

    @Test
    void testCalculateGrade() {
        assertEquals("A", GradeCalculator.calculateGrade(95));
        assertEquals("B", GradeCalculator.calculateGrade(80));
        assertEquals("C", GradeCalculator.calculateGrade(65));
        assertEquals("D", GradeCalculator.calculateGrade(45));
        assertEquals("F", GradeCalculator.calculateGrade(30));
    }

    @Test
    void testGetGradeFromMarks() {
        int[] marks = {90, 80, 70};
        assertEquals("B", GradeCalculator.getGradeFromMarks(marks));
    }

    @Test
    void testEmptyMarksArrayThrowsException() {
        int[] marks = {};
        assertThrows(IllegalArgumentException.class, () -> GradeCalculator.calculateAverage(marks));
    }
}