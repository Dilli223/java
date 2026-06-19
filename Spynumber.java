import java.util.*;
class SpyNumber
{
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) 
    {
        int n =sc.nextInt();
        int sum=0;
        int product=1;
        while(n>0)
        {
            int ld= n%10;
            n=n/10;
            sum=sum+ld;
            product=product*ld;
        }
        System.err.println("sum =" + sum);
        System.err.println("product ="+ product );
        if(sum==product)
           System.out.println("It is a SpyNumber");
        else
           System.out.println("It is not a SpyNumber");
    }
}