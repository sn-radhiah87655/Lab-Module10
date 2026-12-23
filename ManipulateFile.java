/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labmodule10;
import java.io.File;
import java.util.Date;
/**
 * Author: Siti Nur Radhiah Bt Mohamad Hisham
 * Program Name: ManipulateFile.java
 * Description: A Java program to manipulate files
 * Date: 23 December 2026
 * Modified Date: None
 * Version 1.0
 */
public class ManipulateFile {
    
    public static void main(String[] args) {
        File file = new File("input.txt");
        
        System.out.println("Does file exist? \n" + file.exists());
        System.out.println("File has " + file.length() + "byte.");
        System.out.println("Can file be read? \n" + file.canRead());
        System.out.println("Can file be written? \n" + file.canWrite());
        System.out.println("Is it a directory? \n" + file.isDirectory());
        System.out.println("Is it a file? \n" + file.isFile());
        System.out.println("Is it absolute? \n" + file.isAbsolute());
        System.out.println("Is it hidden? \n" + file.isHidden());
        System.out.println("Absolute path: " + file.getAbsolutePath());
        System.out.println("Last modified: " + new Date(file.lastModified()));
        
        File newFile = new File("input_new.txt");
        boolean rename = file.renameTo(newFile);
        System.out.println("Is file renamed? \n" + rename);
        
    }
    
}
