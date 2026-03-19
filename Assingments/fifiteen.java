package Assingments;
import java.util.Scanner;
public class fifiteen {
  // determine number is postive negative or zero 
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the number to be checked ");
    int num =sc .nextInt();
    if(num>0)
    {
      System.out.println("postive");

    }
    else if(num<0)
    {
System.out.println("Negative");
    }
      else {
      System.err.println("ZERO");
    }

  }
  
}
