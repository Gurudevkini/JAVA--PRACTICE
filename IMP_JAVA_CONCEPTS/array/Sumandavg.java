package IMP_JAVA_CONCEPTS.array;
public class Sumandavg
  {
    public static void main(String[] args) {
      System.out.println("Welcome to Array Sum and Average");
      int[] numArray = ArrayUtility.inputArray();
      long sum = sum(numArray);
     int avg =avg(numArray);
     System.out.println("Sum of the numbers is "+sum);
     System.out.println("Average of the numbers is "+ avg);
  
    }

    public static long sum (int[] numArray)
    {
      long sum =0;
      int i=0;
      while(i<numArray.length)
      {
        sum += numArray[i];
         i++;
      }
      return sum;
    }
      
    public static int avg(int[] numArray)
    {
      long sum=sum(numArray);

      return (int)(sum/numArray.length);
    }
    }
  









/* 
// here there is java code to find sum and Avg using j
public class Sumandavg {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
  System.out.println("Welcome to array sum and Average");
  System.out.println("please enter the number of elements");
  int size =sc.nextInt();

  // when you input the array  we dont know the number of array 
  // so what we simply do its
  /* first we have define the size as a integer 
  int [] nums = new int[size];

  
  
  int[] nums =new int[size];
  int i=0;
  while (i<size) {
    // i is the index than the postion will be i+1
    System.out.println("Please enter the element number "+(i+1)+": ");
    nums[i] = sc.nextInt();

  i++;

  }

  }
}
 */