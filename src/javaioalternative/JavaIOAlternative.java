/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaioalternative;

import java.util.Scanner;
/**
 *
 * @author kendi
 */
public class JavaIOAlternative {
 
    static Scanner input = new Scanner (System.in);

public static void main(String[] args){
    
    System.out.println("Kindly input the first number:");
    
    double firstNumber = input.nextDouble();
    
   
    
    System.out.println("Kindly input the second number:");
    
    double secondNumber = input.nextDouble();
    
  
    
    double answer = firstNumber + secondNumber;
    
    System.out.println("The sum of "+firstNumber+
            " and "+secondNumber+" is "+answer);
    
 }
}
   

