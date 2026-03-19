package Assingments;

import java.util.Scanner;

public class thirty {
  public static long fact(int num )
  {
    int result=1 ;
    for(int i=1; i<=num; i++)
    {
    result = result*i;
    }
 return result ;
  }
  public static void main(String[] args) {
  System.out.println("Enter the Number whose factorial need to be calulated ");  
    Scanner Sc=new Scanner(System.in);
       int num= Sc.nextInt();
System.out.println("Factorial of " +num + " Numbers would be " +fact(num));
  }
}
