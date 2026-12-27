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

public class ACT3 {
    public static void main(String[] args) {
        File file = new File("input_renamed.txt");

        try (Scanner input = new Scanner(file)) {
            while (input.hasNext()) {
                System.out.println(input.next());
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + file.getAbsolutePath());
        }
    }
}

