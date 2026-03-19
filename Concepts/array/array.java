package Concepts.array;

public class array {
  public static void main(String args[])
  {
    // IF SIZE IS DEFINED THAN THIS IS YOU CAN USED 
  // int[] myArr = new int[5];
  // myArr[0]=98;
  //   myArr[1]=34;
  //     myArr[2]=48;
  //       myArr[3]=91;
  //         //myArr[5]=98;

  // IF SIZE IS NOT DEFINE THIS IS BEEM USED
  int[] myArr= {97,34,44,45,54};
  //int index =2;
          System.out.println(myArr[0]); 
          System.out.println(myArr[1]);
         // System.out.println(myArr[index]);
int index=0;
while(index < myArr.length)
{
   System.out.println(myArr[index]);
   index++;
} 
  }
}