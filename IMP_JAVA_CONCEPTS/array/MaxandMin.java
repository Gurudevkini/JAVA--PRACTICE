package IMP_JAVA_CONCEPTS.array;
import java.util.Scanner;
public class MaxandMin {
  public static void main(String[] args) {
     System.out.println("Find the Max and Min Element ");
     Scanner sc = new Scanner(System.in);
     int [] numArr = ArrayUtility.inputArray();

     int min = min(numArr);
     int max = max(numArr);
     System.out.println("Min of the Array is " + min);
     System.out.println("Min of the Array is " + max);
  }

  public static int min(int[] numArr)
  {
    int min = Integer.MAX_VALUE;
    int i=0;
    while(i<numArr.length)
    {
      if(min>numArr[i])
      {
      min = numArr[i];
      }i++;
    }
    return 0;
  }
  public static int max(int [] numArr)
  {
    if(numArr.length ==0)
    {

      return Integer.MIN_VALUE;
    }
    int  max= numArr[0];
    int i=1;
    while(i<numArr.length)
      {
        if(max<numArr[i])
        {
          max=numArr[i];
        }
        i++;
      } 
    return 0;
  }
}
