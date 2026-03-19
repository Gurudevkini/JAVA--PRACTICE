package Assingments;
import java.util.Scanner;
public class thirtyfive {
  public static int reverse(int num)
  {
     int newnum =0;
     while(num>0)
     {
      int digit = num%10;
      newnum = newnum*10 + digit;
       num/=10;
     }
    return newnum;
  }
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the Number whose revse need to be calulated");
    int num=sc.nextInt();
    int reverse=reverse(num);
    System.out.println("Reverse of your number is" +reverse);
  } 
}
