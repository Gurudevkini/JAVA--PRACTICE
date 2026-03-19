package Assingments;
import java.util.*;
public class eighteen {
  public static void main(String[] args) {
    Scanner Sc=new Scanner(System.in);
    System.out.println("Enter the year:");
        int year= Sc.nextInt();
        if(year%400 ==0)
        {
          System.out.println("Your YEar is leap year");
        }
        else if (year%100 ==0) {
          System.out.println("Your Year is not a leap year ");
          
        }
        else if (year%4==0)
          {
            System.out.println("Your year is a leap year");
          }
        else
        {
          System.out.println("Your year is not a year ");
        }
    

  }
  
}
