package Assingments;
import java.util.Scanner;
public class thiritysix {

  public static void fab(int num)
{
    if(num < 0) return;

    int first = 0;
    int second = 1;

    while(first <= num)
    {
        System.out.println(first);

        int third = first + second;
        first = second;
        second = third;
    }
}

  public static void main(String[] args) {
    Scanner Sc=new Scanner(System.in);
    System.out.println("Calculate the fibonaicc Series");
    System.out.println("Enter the Number");
    int number=Sc.nextInt();
  System.out.println("here is the fibonacci Series ");
   fab(number);
  }
}
