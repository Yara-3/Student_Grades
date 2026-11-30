/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.stydent_grades;

import java.util.Scanner;

/**
 *
 * @author Ahmed abdelhafez
 */
public class Stydent_Grades {

    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

          int NUM_STUDENTS = 5;
         int NUM_SUBJECTS = 3;

        String[] studentNames = new String[NUM_STUDENTS];
        double[][] grades = new double[NUM_STUDENTS][NUM_SUBJECTS];
////////////////////////////////
        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            studentNames[i] = input.nextLine();

            for (int j = 0; j < NUM_SUBJECTS; j++) {
                while (true) {
                    System.out.print("Enter grade for Subject " + (j + 1) );
                    double grade = input.nextDouble();

                    if (grade >= 0 && grade <= 100) {
                        grades[i][j] = grade;
                        break;
                    } else {
                        System.out.println("Invalid grade.");
                    }
                }
            }
            input.nextLine(); 
            System.out.println("-----------------------------------");
        }

        int choice;
        do {
            System.out.println("\n========= Main Menu =========");
            System.out.println("1. Show All Students names.");
            System.out.println("2. Show all Students grades in each subject.");
            System.out.println("3. Search Student by name.");
            System.out.println("4. Count Passed Students");
            System.out.println("0. Exit");
            System.out.println("=============================");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- All Students Names ---");
                    for (int i = 0; i < NUM_STUDENTS; i++) {
                        System.out.println((i + 1) + ". " + studentNames[i]);
                    }
                    break;

                case 2:
                    System.out.println("\n--- Students Grades & Letter Grades ---");
                    for (int i = 0; i < NUM_STUDENTS; i++) {
                        System.out.print(studentNames[i] + " -> ");
                        for (int j = 0; j < NUM_SUBJECTS; j++) {
                            double g = grades[i][j];
                            char letter;
                            if (g >= 85) {
                                letter = 'A';
                            } else if (g >= 75) {
                                letter = 'B';
                            } else if (g >= 65) {
                                letter = 'C';
                            } else if (g >= 50) {
                                letter = 'D';
                            } else {
                                letter = 'F';
                            }
                            System.out.print("Sub" + (j + 1) + ": " + g + " (" + letter + ")  ");
                        }
                        System.out.println();
                    }

                    System.out.println("\n--- Subjects Statistics (Average & Highest) ---");
                    for (int j = 0; j < NUM_SUBJECTS; j++) {
                        double sum = 0;
                        double highest = grades[0][j];

                        for (int i = 0; i < NUM_STUDENTS; i++) {
                            sum += grades[i][j];
                            if (grades[i][j] > highest) {
                                highest = grades[i][j];
                            }
                        }
                        double average = sum / NUM_STUDENTS;
                        System.out.println("Subject " + (j + 1) + " -> Average: " + average + " | Highest Grade: " + highest);
                    }
                    break;

                case 3:
                    System.out.print("Enter student name to search: ");
                    String searchName = input.nextLine();
                    boolean found = false;

                    for (int i = 0; i < NUM_STUDENTS; i++) {
                        if (studentNames[i].equalsIgnoreCase(searchName)) {
                            System.out.print("Found! " + studentNames[i] + " Grades: ");
                            for (int j = 0; j < NUM_SUBJECTS; j++) {
                                double g = grades[i][j];
                                char letter;
                                if (g >= 85) {
                                    letter = 'A';
                                } else if (g >= 75) {
                                    letter = 'B';
                                } else if (g >= 65) {
                                    letter = 'C';
                                } else if (g >= 50) {
                                    letter = 'D';
                                } else {
                                    letter = 'F';
                                }
                                System.out.print("Sub" + (j + 1) + ": " + g + " (" + letter + ")  ");
                            }
                            System.out.println();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    int passedCount = 0;

                    for (int i = 0; i < NUM_STUDENTS; i++) {
                        boolean passedAllSubjects = true;
                        for (int j = 0; j < NUM_SUBJECTS; j++) {
                            if (grades[i][j] < 50) {
                                passedAllSubjects = false;
                                break;
                            }
                        }
                        if (passedAllSubjects) {
                            passedCount++;
                        }
                    }

                    System.out.println("Number of Passed Students: " + passedCount);
                    break;

                case 0:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        input.close();
    }
}
