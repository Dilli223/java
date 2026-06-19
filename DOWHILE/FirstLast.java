class FirstLast
{
    public static void main(String[] args)
    {
        int n=34567;
        int lastDigit= n % 10;
        n=n/10;
        System.out.println(lastDigit);
        System.out.println(n);
        int sum=0;
        while(n>9)
        {
            int digit=n%10;
            sum=sum+digit;
            n=n/10;
        }
        System.out.println(n);
        int sum2 = lastDigit+n;
        System.out.println(sum2);
        System.out.println(sum);
        if(sum==sum2)
           System.out.println(" It is Xylern Number");
        System.out.println("It is Pholem Number");

    }
}