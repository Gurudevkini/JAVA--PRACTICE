package Concepts.array;

public class twodimarray  {
  public static void main(String[] args) {
    int [][] arr ={};
    int [][] arr1= {{}};
        int [][] arr2= {{}, {}};
        System.out.println(arr.length);
          System.out.println(arr1.length);
              System.out.println(arr2.length);

              // inserting the element using First Method
              int [][] myArr= new int[2][3];
              myArr[0][0]=9;
      
              // inserting the element using the seconcd method
              int[][] array= {{1,2,3},{4,5,6}};
              System.out.println(arr[0].length);


              int j=0;
              while(j<arr.length)
              {
                int i=0;
                System.out.println(arr[i][i] + " ");

              }
              // When the Size picks the length than there is no issues but when you fix the 
              //size it must be like you have choose the
  }
}
