/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quadraticformular;

/**
 *
 * @author netha
 */
import java. util.Scanner;
public class Quadraticformular {
public static void quadratic(){ 
      Scanner Input =new Scanner(System.in);
     double  a, b,c;
     System.out.println("Whats the number a of the quadratic formular");
     a = Input.nextDouble();
     
      System.out.println("whats b of the quadratic formular");
      b = Input.nextDouble();
      double b2 = Math.pow(b,2);
   System.out.println("whats c of the quadratic formular");
   c =Input.nextDouble();
   double x1,x2;
  x1=-b+Math.sqrt(b2-4*a*c);
  x2 = -b-Math.sqrt(b2-4*a*c);
  double T,F;
  T =x1/(2*a);
  F=x2/(2*a);
System.out.println("X is equals to "+T+" and "+F);
  }
    public static void main(String[] args) {
        quadratic();
        
    }
}
