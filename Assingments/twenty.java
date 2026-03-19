package Assingments;
import java.util.*;

import javax.sound.midi.Soundbank;
public class twenty {
  public static void main(String[] args) {
    Scanner Sc=new Scanner(System.in);
    System.out.println("Enter the age of the person:");
    int age=Sc.nextInt();
    if(age<13)
    {
      System.out.println("Child");
    }
    else if(age<20)
    {
      System.out.println("Teen");
    }
    else if(age<60){
     System.out.println("Adult");
  }
     else if(age>60)
    {
    System.out.println("Senior");
    }
  }
}
