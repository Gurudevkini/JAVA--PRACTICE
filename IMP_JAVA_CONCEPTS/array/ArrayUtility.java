package IMP_JAVA_CONCEPTS.array;
import java.util.Scanner;
public class ArrayUtility 
{
   public static int[] inputArray ()
   {
     Scanner Sc= new Scanner(System.in);
     System.out.println("Enter the number of elements :");
     int size= Sc.nextInt();
     int[] nums= new int[size];
    int i=0;
    while(i<size)
    {
      System.out.println("Please Enter element no "+(i+1)+ ": ");
      nums[i] = Sc.nextInt();
      i++;
    }
    return nums;
   }
    
   }
   /* Array utility is used  */