package Assingments;
import java.util.*;
public class nineteen {
  public static void main(String[] args) {
    System.out.println("Calculates Grades:");
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter the Grades:");
    int Grade= sc.nextInt();
    if(Grade>90 )
    {
      System.out.println("A");

    }
    else if(Grade>75)
    {
      System.out.println("B");
    }
    else if (Grade >60) {
      System.out.println("C");
    }
    else if(Grade >30)
    {
      System.out.println("D");

    }
    else
    {
      System.out.println("F");
    }
  }
  
}
