package Assingments;
import java.util.*;
public class twentyfour {
  public static void main(String[] args) {
    Scanner Sc=new Scanner(System.in);
    System.out.println("THE BITWISE AND CALULATOR ");
    System.out.println("Enter the first Number");
    int first= Sc.nextInt();
      int res = ~ first ;
    System.out.println("Result "+res);
  }
}