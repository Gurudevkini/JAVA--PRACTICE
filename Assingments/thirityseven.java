package Assingments;
import java.util.Scanner;
public class thirityseven {
  public static void main(String[] args) {
    Scanner Sc=new Scanner(System.in);
   System.out.println("Please enter the Armstrong Number");
    int num= Sc.nextInt();
    System.out.println();
    boolean isArmstrong = isArmstrong(num);
    if(isArmstrong)
    {
      System.out.println("Your Number is Armstrong");
    }else{
      System.out.println("Your number is not a Armstrong");
    }
  }
  public static boolean isArmstrong(int num)
  { int digits =noOfDigits(num);
    return false;
  }
  public static int pow() {
    
  }
    int digits=0;
    while(num>0)
    {
      digits++;
      num/=10;
    }
    return digits;
  }
}