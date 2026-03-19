package Concepts.array;
import java.util.Scanner;
public class searchingArray {
  public static void main(String[] args) {
    Scanner Sc= new Scanner(System.in);
    int[] arr= {3,4,5,6,7,12,23,34,56,767,675,676,0,34};
  System.out.println("Welcome to the Array Searching :");
  System.out.println("Enter the Number that you want to search");
  int num= Sc.nextInt();
  boolean isFound = isFound(arr,num);
  if(isFound)
  {
    System.out.println("WE FOUND THE ARRAY");
  }
  else{
    System.out.println("NOT FOUND THE ARRAY");
  }
}
public static boolean isFound(int[] arr, int num)
{
  int index=0;
  while(index<arr.length)
  {
    if(arr[index]==num)
    
      {
        return true;
      }
    index++;
  }
  return false;  
}
}

//postion = index-1;
