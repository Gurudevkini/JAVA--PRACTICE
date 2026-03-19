package Assingments;
import java.util.Scanner;
public class thrityfour {

// public static int prime( int first)
//   {
//     int gcd=1;
//   int i=2;
//     while(i<= first)
//       {
//         if(i==first)
//         {
//           System.out.println("prime Number");
//         }
//       if(first%i==0)
//       {
//        System.out.println("not a prime number");
//        break;
//       }
//       else{
//          System.out.println("not a prime number");
//          break;
//       }

//            gcd=i;
//       }
//       i++;
//     }
//    return prime(first);
//   }

//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     System.out.println("Checking a number is prime or not");
//     System.out.println("Enter the number to be checked");
//     int number=sc.nextInt();
//     int PRIME = prime(7);
//     System.out.println("The given number is "+PRIME);

//   }
  
// }

  public static boolean isPrime(int num)
  {
    int i=2;
    while(i<num)
    {
      if(num%i==0)
      {
        return false;
      }
      i++;
    }
    return true;
  }
 public static void main(String[] args) {
   Scanner sc=new Scanner(System.in);
    System.out.println("Checking a number is prime or not");
    System.out.println("Enter the number to be checked");
    int number=sc.nextInt();
    Boolean PRIME = isPrime(number);
    if(PRIME)
    {
      System.out.println("Your number is prime");
    }
    else{
      System.out.println("Your number is not a prime ");
    }
 }
}