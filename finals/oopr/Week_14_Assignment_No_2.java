package com.mycompany.ooprproj1;
import java.util.Scanner;

public class Week_14_Assignment_No_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int[][] num = new int[2][6];
        int occur = 0; 
        
        System.out.println("Enter 12 numbers:");
        for (int row = 0; row < num.length; row++) {
            for (int col = 0; col < num[row].length; col++) {
                num[row][col] = scanner.nextInt();
            }
        }
        
        System.out.print("Enter a number to search: ");
        int search = scanner.nextInt();
        boolean found = false;
        
        for (int row = 0; row < num.length; row++) {
            for (int col = 0; col < num[row].length; col++) {
                if (num[row][col] == search) {
                    occur++; 
                    found = true;
                }
            }
        }
        
        if (found) {
            System.out.println("Occurrence/s: " + occur);
        } else {
            System.out.println(search + " was not found in the array.");
        }
        
        scanner.close();
    }
}
