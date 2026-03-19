package Assingments;
import java.nio.channels.Pipe.SourceChannel;
import java.util.*;
public class Fourteen {
  public  static void main(String[] args) {
    System.out.println("CONEVRTING FAHRENHEIT TO CELSIUS ");
     // CONVERT FAHRENHEIT TO CELSIUS
     {Scanner Sc=new Scanner(System.in);
      
      System.out.println("ENTER THE FAHRENHEIT");
      double F=Sc.nextDouble();
     double C=(F-32)*5/9;
       System.out.println("THE CELSIUS IS " +C);
     } 
}
  
  
}
