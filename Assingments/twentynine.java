package Assingments;
import java.util.*;
public class twentynine {
  public static void main(String[] args) {
    Scanner Sc=new Scanner(System.in);
    System.out.println("Enter the number which to be done odd sum ");
    int num= Sc.nextInt();
    int sum = oddSum(num); 
    System.out.println("The odd number Sum is " +sum);

  }
  public static int oddSum(int num)
  {
     int sum=0;
     int i=1;
     while(i<=num)
     {
     sum =sum+ i ;
     i+=2;

     }
     System.out.println();
    return sum;
  }
  
}
