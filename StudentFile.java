/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labmodule10;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
/**
 * Author: Siti Nur Radhiah Bt Mohamad Hisham
 * Program Name: StudentFile.java
 * Description: A Java program to 
 * Date: 23 December 2026
 * Modified Date: None
 * Version 1.0
 */
public class StudentFile {
    public static void main(String[] args) throws FileNotFoundException{
        File file = new File("student.txt");
        Scanner inp = new Scanner(file);
        int i = 0;
        
        String[] name = new String[10];
        double[] mark = new double[10];
        char[] grade = new char[10];
        while(inp.hasNext() && i < 10) {
            name[i] = inp.next();
            mark[i] = inp.nextDouble();
            grade[i] = inp.next().charAt(0);
            i++;
        }
        inp.close();
        
        for (i = 0; i < mark.length -1; i++) {
            for (int k = 0; k < mark.length -1 -i; k++) {
                if (mark[k] < mark[k+1]) {
                    
                    double movMark = mark[k];
                    mark[k] = mark[k+1];
                    mark[k+1] = movMark;
                    
                    String movName = name[k];
                    name[k] = name[k+1];
                    name[k+1] = movName;
                    
                    char movGrade = grade[k];
                    grade[k] = grade[k+1];
                    grade[k+1] = movGrade;
                }
            }
        }//end for loop
        double total = 0;
        for (i = 0; i < mark.length; i++) {
            total += mark[i];
        }
        double avg = total/mark.length;
        
        PrintWriter outp = new PrintWriter("result.txt");
        for (i = 0; i < 10; i++) {
         outp.println("Name: " + name[i]);
         outp.println("Mark: " + mark[i]);
         outp.println("Grade: " + grade[i]);
         outp.println();
        }
        
         outp.println("Total marks: " + total);
         outp.println("Average marks: " + avg);
        
        outp.close();
    }
}
