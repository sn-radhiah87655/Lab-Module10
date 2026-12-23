/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labmodule10;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
/**
 * Author: Siti Nur Radhiah Bt Mohamad Hisham
 * Program Name: Student.java
 * Description: A Java program to sort marks, and calculate total and average
 * Date: 23 December 2026
 * Modified Date: None
 * Version 1.0
 */
public class Student {
    public static void main(String[] args) throws FileNotFoundException{
        File file = new File("student.txt");
        Scanner inp = new Scanner(file);
        
        String[] name = new String[10];
        double[] mark = new double[10];
        char[] grade = new char[10];
        
        int i = 0;
        while (inp.hasNext() && i < 10) {
            name[i] = inp.next();
            mark[i] = inp.nextDouble();
            grade[i] = inp.next().charAt(0);
            i++;
        }//end while
        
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
        
        for (i = 0; i < 10; i++) {
        System.out.println("Name: " + name[i]);
        System.out.println("Mark: " + mark[i]);
        System.out.println("Grade: " + grade[i]);
        System.out.println();
        }
        
        System.out.println("Total marks: " + total);
        System.out.println("Average marks: " + avg);
    }
}
