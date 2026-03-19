package Assingments;
import java.util.*;
public class twentyseven {
  public static void main(String[] args) {
    

  Scanner Sc=new Scanner(System.in);
  System.out.println("WELCOME TO ODD AND EVEN CALULATOR" );
  System.out.println("ENTER YOUR NUMBER");
  int num = Sc.nextInt();
  if((num & 1)==1)
  {
    System.out.println("Your number is odd ");

  }
  else{
    System.out.println("Your Number is Even");
  }
}}