/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package smartkost;

import java.util.Scanner;


public class SmartKost {
    private static Scanner scanner = new Scanner(System.in);
    private static double MonthlyIncome = 0;
    private static double Monthlylimit =0;
    private static int CurrentMonth=0;
    private static String []Month = {"January","February","March","April","May","June","July","September","October","November","Desember"};
 

     
    public static void main(String[] args) {
        
       //MonthlyIncome&Limit
        System.out.print("Enter month number (0-11): ");
                    CurrentMonth = scanner.nextInt();
                    if (CurrentMonth >= 0 && CurrentMonth < 12) {
                        System.out.println("Selected Month : " + Month[CurrentMonth]);
                 
                        System.out.print("Enter Monthly Income for " + Month[CurrentMonth] + ": ");
                        MonthlyIncome = scanner.nextDouble();

                        System.out.print("Enter Monthly Limit for " + Month[CurrentMonth] + ": ");
                        Monthlylimit = scanner.nextDouble();

                    } else {
                        System.out.println("Invalid month");
                    }
    
                    
                   
    }
    
}

