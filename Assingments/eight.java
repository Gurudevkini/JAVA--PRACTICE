package Assingments;

import java.util.Scanner;


public class eight {
  public static void main (String [] args)
  {
    Scanner sc= new Scanner(System.in);
    System.out.println("Welcome to Gurudev's calculator");
    System.out.println("Please Enter First Number:");
    int firstNum = sc.nextInt();
    System.out.println("Please Enter Second Number");
     int SecondNum =sc.nextInt();
     int sum = firstNum + SecondNum ;
     int Sub = firstNum - SecondNum ;
     int mul = firstNum * SecondNum ;
     int div = firstNum / SecondNum ;

     System.out.println("The Sum of " + firstNum +"" + SecondNum + "is: " +sum);
     System.out.println("The Sub of " + firstNum +"" +SecondNum + "is: " +Sub);
     System.out.println("The  multiplication of " +"" + firstNum +SecondNum + "is : " +mul);
     System.out.println("The Sum of" + firstNum +" " +SecondNum + "is : " +div);
  }
  
}
