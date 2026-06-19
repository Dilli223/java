import java.util.*;
class LastDigits
{
    static Scanner sc= new Scanner(System.in);
    public static void main(String[] args) 
    {
      int n=sc.nextInt();
      int LastDigit=0;
      int sum=0;
      while(n>0)
      {
        LastDigit =n%10;
        System.out.print(LastDigit);
        n=n/10;
      }
    }
}