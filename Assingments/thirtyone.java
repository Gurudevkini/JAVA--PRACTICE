package Assingments;
import java.util.Scanner;
public class thirtyone {
  
  public static int sumofdigits(int num)
{
  int sum=0;
  while(num>0)
  {
    sum += num%10;
    num /=10;
  }
  return sum;
}
public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the digits whose sum need to be Calculated :");
    int num=sc.nextInt();
    int SUM=sumofdigits(num);
    System.out.println("sum of digits is " +SUM);

}
}