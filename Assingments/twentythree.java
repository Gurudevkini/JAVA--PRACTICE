package Assingments;
import java.util.*;
public class twentythree {
  public static void main(String[] args) {
    Scanner Sc=new Scanner(System.in);
    System.out.println("THE BITWISE AND CALULATOR FOR XOR ");
    System.out.println("Enter the first Number");
    int first= Sc.nextInt();
    System.out.println("Enter the second Number ");
    int second =Sc.nextInt();
    int res= first ^ second ;
    System.out.println("Result "+res);
  }
}