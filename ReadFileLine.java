/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labmodule10;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
/**
 * Author: Siti Nur Radhiah Bt Mohamad Hisham
 * Program Name: ReadFileLine.java
 * Description: A Java program to display content from .txt file by line
 * Date: 23 December 2026
 * Modified Date: None
 * Version 1.0
 */
public class ReadFileLine {
    public static void main (String[] args) throws FileNotFoundException{
        File file = new File("input_new.txt");
        Scanner inp = new Scanner(file);

        while (inp.hasNext()){
            String line = inp.nextLine();
            System.out.println(line);
        }
        
        inp.close();
    }
}
