/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab.pkg10;

/**
 *
 * @author User
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class ACT5 {
    public static void main(String[] args) {
        final int SIZE = 10;
        String[] names = new String[SIZE];
        double[] marks = new double[SIZE];
        char[] grades = new char[SIZE];

        File inputFile = new File("student.txt");
        int count = 0;

        try (Scanner input = new Scanner(inputFile)) {
            while (input.hasNext() && count < SIZE) {
                names[count] = input.next();
                marks[count] = input.nextDouble();
                grades[count] = input.next().charAt(0);
                count++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + inputFile.getAbsolutePath());
            return;
        }

        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - 1 - i; j++) {
                if (marks[j] < marks[j + 1]) {
                    double tempMark = marks[j];
                    marks[j] = marks[j + 1];
                    marks[j + 1] = tempMark;

                    String tempName = names[j];
                    names[j] = names[j + 1];
                    names[j + 1] = tempName;

                    char tempGrade = grades[j];
                    grades[j] = grades[j + 1];
                    grades[j + 1] = tempGrade;
                }
            }
        }

        double total = 0.0;
        for (int i = 0; i < count; i++) {
            total += marks[i];
        }
        double average = (count > 0) ? total / count : 0.0;

        File outputFile = new File("result.txt");
        try (PrintWriter writer = new PrintWriter(outputFile)) {
            writer.printf("%-15s %-10s %-6s%n", "Name", "Marks", "Grade");
            for (int i = 0; i < count; i++) {
                writer.printf("%-15s %-10.2f %-6c%n", names[i], marks[i], grades[i]);
            }
            writer.printf("Total Marks: %.2f%n", total);
            writer.printf("Average Marks: %.2f%n", average);
            System.out.println("Results written to " + outputFile.getAbsolutePath());
        } catch (FileNotFoundException e) {
            System.out.println("Cannot write to file: " + outputFile.getAbsolutePath());
        }
    }
}
    

