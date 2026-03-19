package IMP_JAVA_CONCEPTS.array;
import java.util.Scanner;
public class NumberofOcc {
  // How many times the number has been occured in the Array
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Calculating the No of Ocurrances :");
    int size[] = ArrayUtility.inputArray();
    System.out.println("Now Enter the number you have to find:");
    int num = sc.nextInt();
    int occr = NOO(size, num);
    System.out.println("Your element is found  " +occr + "times is there ");
  
  }
  public static int NOO(int[] numArr, int num) {
    int occ =0;
    int i=0;
  while(i<numArr.length)
  {
    if(numArr[i] == num)
      
    {
      i++;
      occ++;
    }
  }
    return occ;
  }
}
