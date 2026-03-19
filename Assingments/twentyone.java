package Assingments;
import java.util.*;
public class twentyone {
  public static void main(String[] args) {
    Scanner Sc= new Scanner(System.in);
    System.out.println("THIS IS A BITWISE OPERATOR ");
    System.out.println("Enter the first number");
    int first = Sc.nextInt();
    System.out.println("Enter the Second number");
    int second =Sc.nextInt();
    int result= first & second;
    System.out.println("RESULT IS =" +result);
  }
}
