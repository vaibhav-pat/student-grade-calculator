package com.example;

public class GradeCalculator {

    // Calculate average percentage
    public static double calculateAverage(int[] marks) {
        if (marks == null || marks.length == 0) {
            throw new IllegalArgumentException("Marks array cannot be empty or null");
        }

        double sum = 0;
        for (int mark : marks) {
            if (mark < 0 || mark > 100) {
                throw new IllegalArgumentException("Invalid mark: " + mark);
            }
            sum += mark;
        }
        return sum / marks.length;
    }

    // Assign grade based on average
    public static String calculateGrade(double average) {
        if (average < 0 || average > 100) {
            throw new IllegalArgumentException("Invalid average: " + average);
        }
        if (average >= 90) return "A";
        else if (average >= 75) return "B";
        else if (average >= 60) return "C";
        else if (average >= 40) return "D";
        else return "F";
    }

    // Helper method to get grade directly from marks array
    public static String getGradeFromMarks(int[] marks) {
        double avg = calculateAverage(marks);
        return calculateGrade(avg);
    }
}