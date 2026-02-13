/*
 * Class: CMSC203
 * Instructor: Professor Tanveer
 * Description: 
 * Due: 02/10/2026
 * Platform/compiler: Eclipse, Java 25, Linux 
 * I pledge that I have completed the programming assignment 
 * independently. I have not copied the code from a student or 
 * any source. I have not given my code to any student. 
 * Print your Name here: Kyle Dinardi
 */

import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

public class GradeCalculator {
	public static void main(String[] args) throws Exception {
		System.out.println("Loading configuration from gradeconfig.txt...");
		File gradeConfig = new File("gradeconfig.txt");
		boolean isDefaultConfig = !gradeConfig.exists();
		int categoryCount = 0;
		String courseName = null;

		String category1 = null;
		String category2 = null;
		String category3 = null;

		int weight1 = 0;
		int weight2 = 0;
		int weight3 = 0;

		if (!isDefaultConfig) {
			try (Scanner inputFile = new Scanner(gradeConfig)) {
				courseName = inputFile.nextLine();
				categoryCount = inputFile.nextInt();

				for (int i = 0; i < categoryCount; i++) {
					switch (i) {
					case 0 -> {
						category1 = inputFile.next();
						weight1 = inputFile.nextInt();
					}
					case 1 -> {
						category2 = inputFile.next();
						weight2 = inputFile.nextInt();
					}
					case 2 -> {
						category3 = inputFile.next();
						weight3 = inputFile.nextInt();
					}
					}

					if (weight1 < 0 || weight2 < 0 || weight3 < 0) {
						isDefaultConfig = true;
					}
				}

				if (weight1 + weight2 + weight3 != 100) {
					isDefaultConfig = true;
				}

				System.out.println("Configuration loaded successfully.");
			}
		}

		if (isDefaultConfig) {
			System.out.println("Invalid or missing file.");
			System.out.println("\nUsing default configuration.");
			System.out.println(" Course: CMSC203 Computer Science I");

			System.out.println(" Projects 40");
			System.out.println(" Quizzes 30");
			System.out.println(" Exams 30");
			courseName = "CMSC203 Computer Science I";
			categoryCount = 3;

			category1 = "Projects";
			category2 = "Quizzes";
			category3 = "Exams";

			weight1 = 40;
			weight2 = 30;
			weight3 = 30;
		}

		System.out.println("\nUsing input file: grades_input.txt");
		System.out.println("Using output file: grades_report.txt");
		File gradesInput = new File("grades_input.txt");

		String firstName = null;
		String lastName = null;
		double average1 = 0;
		double average2 = 0;
		double average3 = 0;

		if (gradesInput.exists()) {
			try (Scanner inputFile = new Scanner(gradesInput)) {
				firstName = inputFile.nextLine();
				lastName = inputFile.nextLine();
				String currentCategory = category1;

				for (int i = 0; i < categoryCount; i++) {
					String inputCategory = inputFile.nextLine();
					int scoreCount = inputFile.nextInt();
					double categorySum = 0;

					if (i == 1) {
						currentCategory = category2;
					}

					if (i == 2) {
						currentCategory = category3;
					}

					if (currentCategory.equals(inputCategory)) {
						for (int j = 0; j < scoreCount; j++) {
							categorySum += inputFile.nextDouble();
						}

						switch (i) {
						case 0 -> average1 = categorySum / scoreCount;
						case 1 -> average2 = categorySum / scoreCount;
						case 2 -> average3 = categorySum / scoreCount;
						}
					} else {
						System.out.println(currentCategory + " not found. Skipping category.");
						inputFile.nextLine();
					}

					if (inputFile.hasNext()) {
						inputFile.nextLine();
					}
				}
			}
		} else {
			System.out.println("Unable to read \"grades_input.txt\"");
			System.out.println("Exiting program.");
			System.exit(0);
		}

		double weightedSum = average1 * weight1 + average2 * weight2 + average3 * weight3;
		double overallAverage = weightedSum / 100;
		char letterGrade;

		if (overallAverage >= 90) {
			letterGrade = 'A';
		} else if (overallAverage >= 80) {
			letterGrade = 'B';
		} else if (overallAverage >= 70) {
			letterGrade = 'C';
		} else if (overallAverage >= 60) {
			letterGrade = 'D';
		} else {
			letterGrade = 'F';
		}

		String resultTemplate = " %s(%s): average = %.2f\n";
		System.out.printf("\nStudent: %s %s\n", firstName, lastName);
		System.out.println("Course: " + courseName);
		System.out.println("\nCategory Results:");
		System.out.printf(resultTemplate, category1, weight1, average1);

		if (categoryCount > 1) {
			System.out.printf(resultTemplate, category2, weight2, average2);
		}

		if (categoryCount > 2) {
			System.out.printf(resultTemplate, category3, weight3, average3);
		}

		char yOrN = 0;
		String gradeModifier = "";

		if (letterGrade == 'F') {
			System.out.println("\nOverall numeric average: " + overallAverage);
			System.out.println("Letter grade: " + letterGrade);
		} else {
			try (Scanner keyboard = new Scanner(System.in)) {

				do {
					System.out.println("\nApply +/- grading? (Y/N): ");
					yOrN = keyboard.nextLine().charAt(0);

					switch (yOrN) {
					case 'y', 'Y' -> {
						if (overallAverage % 10 >= 8) {
							gradeModifier = "+";
						}

						if (overallAverage % 10 <= 2) {
							gradeModifier = "-";
						}

						System.out.printf("\nOverall numeric average: %.2f", overallAverage);
						System.out.println("\nBase letter grade: " + letterGrade);
						System.out.println("Final letter grade: " + letterGrade + gradeModifier);
					}

					case 'n', 'N' -> {
						System.out.println("\nOverall numeric average: " + overallAverage);
						System.out.println("Letter grade: " + letterGrade);
					}

					default -> System.out.println("Invalid Command: Please enter 'Y' or 'N'");
					}
				} while (yOrN != 'y' && yOrN != 'Y' && yOrN != 'n' && yOrN != 'N');
			}
		}

		try (PrintWriter outputFile = new PrintWriter("grades_report.txt")) {
			if (isDefaultConfig) {
				outputFile.println("Using default configuration");
			} else {
				outputFile.println("Using gradeconfig.txt");
			}

			outputFile.printf("\nStudent: %s %s\n", firstName, lastName);
			outputFile.println("Course: " + courseName);
			outputFile.println("\nCategory Results:");
			outputFile.printf(resultTemplate, category1, weight1, average1);

			if (categoryCount > 1) {
				outputFile.printf(resultTemplate, category2, weight2, average2);
			}

			if (categoryCount > 2) {
				outputFile.printf(resultTemplate, category3, weight3, average3);
			}

			outputFile.printf("\nOverall numeric average: %.2f", overallAverage);

			if (yOrN == 'y' || yOrN == 'Y') {
				outputFile.println("\nBase letter grade: " + letterGrade);
				outputFile.println("Final letter grade: " + letterGrade + gradeModifier);
			} else {
				outputFile.println("Letter grade: " + letterGrade);
			}
		}

		System.out.println("\nSummary written to grades_report.txt");
		System.out.println("Program complete. Goodbye!");
	}
}
