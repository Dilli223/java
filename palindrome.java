import java.util.*;
class Palindrome
{
    static Scanner sc= new Scanner(System.in);
    public static void main(String[] args) 
    {
      int n=sc.nextInt();
      int rev=0;
      int dup=n;
      while(n>0)
      {
        int LastDigit =n%10;
        rev=rev*10+LastDigit;
        n=n/10;
      }
      System.out.println("Reverse= "+ rev);  
         
      if(dup==rev)
         System.out.print("Palindrome");
      else
         System.out.println("Not a Palindrome");

    }
}