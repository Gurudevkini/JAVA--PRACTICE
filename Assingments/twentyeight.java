package Assingments;
import java.util.*;
public class twentyeight {
  public static void multiplication(int num ) {
    int i=1;
    while (i<=10) {

      System.out.println( num + "X" +i +"="+ (num*i) );
        i++;
    }
    
  }
  public static void main(String[] args) {
    Scanner input= new Scanner (System.in);
    System.out.println("Enter the number to be get the multiplication table");
     int num =input.nextInt();
    multiplication(num);
  }
  
}
