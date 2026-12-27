/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab.pkg10;

/**
 *
 * @author User
 */
import java.io.File;
import java.util.Date;
public class ACT1 {
    public static void main(String[] args) {
        File file = new File("input.txt");

        System.out.println("exists(): " + file.exists());
        System.out.println("length(): " + file.length());
        System.out.println("canRead(): " + file.canRead());
        System.out.println("canWrite(): " + file.canWrite());
        System.out.println("isDirectory(): " + file.isDirectory());
        System.out.println("isFile(): " + file.isFile());
        System.out.println("isAbsolute(): " + file.isAbsolute());
        System.out.println("isHidden(): " + file.isHidden());
        System.out.println("getAbsolutePath(): " + file.getAbsolutePath());
        System.out.println("lastModified(): " + new Date(file.lastModified()));

        File renamedFile = new File("input_renamed.txt");
        boolean renamed = file.renameTo(renamedFile);
        System.out.println("renameTo(): " + renamed);
    }
}


    
