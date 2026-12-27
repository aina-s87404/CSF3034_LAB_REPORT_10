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

public class ACT2 {
   
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("input_renamed.txt");
        Scanner input = new Scanner(file);

        while (input.hasNextLine()) {
            System.out.println(input.nextLine());
        }

        input.close();
    }
}


