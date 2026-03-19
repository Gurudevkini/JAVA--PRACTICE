package Assingments;
import java.util.Scanner ;
public class thritythree {

  public static int least(int num1, int num2)
  {
    if(num1< num2)
    {
      return num1;
    } else{
      return num2;
    }
  }

  public static int gcd( int first , int second)
  {
    int gcd=1;
  int i=2;
  int least= least( first, second );
    while(i<= least)
      {
      if(first%i==0 && second%i==0)
      {
           gcd=i;
      }
      i++;
    }
   return gcd;
  }
  
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    // Program to find the GCD of two numbers 
    System.out.println("Please enter the first Number ");
     int first = sc.nextInt();
    System.out.println("Please enter the second Number ");
    int second = sc.nextInt();
    int GCD = gcd(first, second);
    System.out.println("THE GCD OF 2 numbers is " + GCD);
  }
}
