package com.example;

public class Main {
	public static void main(String[] args) {
		int[] marks = {85, 90, 78};
		double avg = GradeCalculator.calculateAverage(marks);
		String grade = GradeCalculator.calculateGrade(avg);
		System.out.println("Average: " + avg);
		System.out.println("Grade: " + grade);
	}
}


