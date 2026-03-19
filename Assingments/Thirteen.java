package Assingments;
import java.util.*;
public class Thirteen {
  public static void main(String[] args) {

System.out.println("CALULATING THE COMPOUND INTERST");
  Scanner Sc= new Scanner(System.in);
  System.out.println("Enter the princpal amt:");
  double p= Sc.nextDouble();
  System.out.println("Enter the time");
  int t=Sc.nextInt();
  System.out.println("Enter the rate of intrest ");
  double r=Sc.nextDouble();
  double  COMPOUND_Interst = p*1+(r/100)*t;
  System.out.println("THE COMPOUNDINTERSET AMT IS =" +COMPOUND_Interst );

  }

}
