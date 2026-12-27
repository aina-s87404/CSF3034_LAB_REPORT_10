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
import java.util.Scanner;

public class ACT4 {
    public static void main(String[] args) throws FileNotFoundException {
        final int SIZE = 10;
        String[] names = new String[SIZE];
        double[] marks = new double[SIZE];
        char[] grades = new char[SIZE];

        File file = new File("student.txt");
        Scanner input = new Scanner(file);

        int count = 0;
        while (input.hasNext() && count < SIZE) {
            names[count] = input.next();
            marks[count] = input.nextDouble();
            grades[count] = input.next().charAt(0);
            count++;
        }
        input.close();

        // Sort descending by marks (swap parallel arrays together)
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
        System.out.printf("%-15s %-10s %-6s%n", "Name", "Marks", "Grade");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-15s %-10.2f %-6c%n", names[i], marks[i], grades[i]);
            total += marks[i];
        }

        double average = (count > 0) ? total / count : 0.0;
        System.out.printf("Total Marks: %.2f%n", total);
        System.out.printf("Average Marks: %.2f%n", average);
    }
}
    

