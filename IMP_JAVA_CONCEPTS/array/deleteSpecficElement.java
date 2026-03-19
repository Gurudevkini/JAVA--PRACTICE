package IMP_JAVA_CONCEPTS.array;

import java.util.Scanner;

public class deleteSpecficElement {
  public static void main(String[] args) {
Scanner sc= new Scanner(System.in);

    System.out.println("Welcome to Array Deletion \n");
    int [] numArr= ArrayUtility.inputArray();
    System.out.println("Now,Enter the number that you want to delete");
    int numtodel = sc.nextInt();
    int newArr = delNo(numArr, numtodel)
    displayArray(newArr);
    System.out.println("Here is the new array");

  }
  public static int[] delNo(int[] numArr, int numtodel)
  {
   int occr = NumberofOcc.NOO(numArr, numtodel);
   if(occr ==0)
   {
    return numArr;
   }
   int newSize = numArr.length-occr;
  int[] newArr = new int[newSize];

  int i=0,j=0;
  while(i<numArr.length)
  {
  if(numArr[i] != numtodel)
  {
    newArr[j]=numArr[i];
  }
  }
  }
}


public static void displayArray(int[] numArray)
{
  int i=0;
  while(i<numArray.length)
    {
  System.out.println(numArray[i]+"");
    }
}








// all the elements should be copyied than the number you have inserted shouldnt be copied
//thats how we slove this problem 