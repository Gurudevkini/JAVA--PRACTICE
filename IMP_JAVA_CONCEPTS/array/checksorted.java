package IMP_JAVA_CONCEPTS.array;
import java.util.Scanner;
public class checksorted {

public static void main(String[] args) {
  System.out.println("CHECKING THE ARRAY IS SORTED OR NOT");
  System.out.println();
int[] numArr = inputArray();
boolean isInc = isIncreasing( numArr);
boolean isDec = isDecreasing(numArr);

if(isInc||isDec)
{
  System.out.println("YOUR ARRAY IS SORTED ");
} else{
  System.out.println("YOUR ARRAY IS UNSORTED");
}

}



public static boolean isIncreasing(int[] numArr)

{
  int i=1;
  while (i<numArr.length) {
     if(numArr[i] < numArr[i-1])
      {
        return false;
      } 
    i++;
      }
  return true;
    }



 public static boolean isDecreasing(int[] numArr)
 {
    int i=1;
    while(i< numArr.length)
    {
      if(numArr[i]>numArr[i-1])
      {
        return false;
      }
      i++;

    }
  return false;
 }

  public static int[] inputArray()

  {
  Scanner sc = new Scanner(System.in);
 System.out.println("Enter the number of elements");
  int size = sc.nextInt();
  int[] nums= new int[size];
  int i=0;
  while(i<size)
  {
    System.out.println("Please Enter the Element Number "+(i+1)+":");
    nums[i]= sc.nextInt();
   i++; 
  }
  return nums;
  }
}

// Either the Array should be in the increasing order or  decesring order NOTE :-it should be in completely sorted 
// 