package Assingments;
import java.util.Scanner;
public class thritytwo {
  // LCM = sabse chotha esa number that could be divied by both 
  // there should a number like 15 20 60 
  public static int LCM(int first, int second)
  {
    int i=1;
    while(true)
    {
      int factor= first*i;
      if(factor %second ==0)
      {
         return factor;
      }
      i++;
    }

  }
  public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.println("Please Enter Your Number:");
    int first=sc.nextInt();
    System.out.println("Enter the Second Number ");
    int second = sc.nextInt();
     int lcm=  LCM(first,second);
   System.out.println("LCM OF 2 Numbers is " +lcm);
  }
  
}
