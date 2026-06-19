import java.util.*;
class Reverse
{
    static Scanner sc= new Scanner(System.in);
    public static void main(String[] args) 
    {
      int n=sc.nextInt();
      int LastDigit=0;
      int rev=0;
      while(n>0)
      {
        LastDigit =n%10;
        rev=rev*10+LastDigit;
        n=n/10;
      }
      System.out.println(rev);
    }
}