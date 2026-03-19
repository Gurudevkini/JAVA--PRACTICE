package Assingments;

import java.util.*;

public class twelve
{
//SIMPLE INTERST 
public static void main(String[] args) {
  System.out.println("CALULATING THE SIMPLE INTERST");
  Scanner Sc= new Scanner(System.in);
  System.out.println("Enter the princpal amt:");
  double p= Sc.nextDouble();
  System.out.println("Enter the time");
  int t=Sc.nextInt();
  System.out.println("Enter the rate of intrest ");
  double r=Sc.nextDouble();
  double  Simple_Interst = (p*t*r)/100;
  System.out.println("THE SIMPLE INTERSET AMT IS =" +Simple_Interst );



}
} 