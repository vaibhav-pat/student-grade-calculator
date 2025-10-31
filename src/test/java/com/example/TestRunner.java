package com.example;

public class TestRunner {
	private static int total = 0;
	private static int passed = 0;

	private static void assertEquals(String name, double expected, double actual) {
		total++;
		if (Double.compare(expected, actual) == 0) {
			passed++;
			System.out.println("[PASS] " + name);
		} else {
			System.out.println("[FAIL] " + name + " - expected=" + expected + ", actual=" + actual);
		}
	}

	private static void assertEquals(String name, String expected, String actual) {
		total++;
		if ((expected == null && actual == null) || (expected != null && expected.equals(actual))) {
			passed++;
			System.out.println("[PASS] " + name);
		} else {
			System.out.println("[FAIL] " + name + " - expected=" + expected + ", actual=" + actual);
		}
	}

	private static void assertThrows(String name, Runnable code) {
		total++;
		try {
			code.run();
			System.out.println("[FAIL] " + name + " - expected exception not thrown");
		} catch (IllegalArgumentException ex) {
			passed++;
			System.out.println("[PASS] " + name);
		} catch (Throwable t) {
			System.out.println("[FAIL] " + name + " - unexpected exception: " + t);
		}
	}

	public static void main(String[] args) {
		// testCalculateAverage
		int[] marks1 = {80, 90, 100};
		assertEquals("testCalculateAverage", 90.0, GradeCalculator.calculateAverage(marks1));

		// testCalculateAverageWithInvalidMarks
		int[] marksInvalid = {50, -10, 70};
		assertThrows("testCalculateAverageWithInvalidMarks", () -> GradeCalculator.calculateAverage(marksInvalid));

		// testCalculateGrade
		assertEquals("testCalculateGrade_A", "A", GradeCalculator.calculateGrade(95));
		assertEquals("testCalculateGrade_B", "B", GradeCalculator.calculateGrade(80));
		assertEquals("testCalculateGrade_C", "C", GradeCalculator.calculateGrade(65));
		assertEquals("testCalculateGrade_D", "D", GradeCalculator.calculateGrade(45));
		assertEquals("testCalculateGrade_F", "F", GradeCalculator.calculateGrade(30));

		// testGetGradeFromMarks
		int[] marks2 = {90, 80, 70};
		assertEquals("testGetGradeFromMarks", "B", GradeCalculator.getGradeFromMarks(marks2));

		// testEmptyMarksArrayThrowsException
		int[] empty = {};
		assertThrows("testEmptyMarksArrayThrowsException", () -> GradeCalculator.calculateAverage(empty));

		System.out.println();
		System.out.println("Passed " + passed + "/" + total + " tests");
		if (passed != total) {
			System.exit(1);
		}
	}
}


