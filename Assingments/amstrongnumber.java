package Assingments;

public class amstrongnumber {
  public static void main(String[] args) {
    int num=1534, count=0, armstrong =0;
    int n=num, m=num;
    while(n!=0)
    {
      count ++;
      n/=10;
    }
    for(int i=0; i<count; i++)
    {
      n=m%10;
      armstrong += (int)Math.pow(n, count);
      m/=10;
    }
    if(num==armstrong)
      System.out.println("armstrong number");
    else
      System.out.println("not a armstrong number");
  }
  
}
