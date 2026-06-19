class NeonNumber
{
    public static void main(String[] args) 
    {
        int n=8;
        int product=n*n;
        int sum=0;
        while(n>0)
        {
            int lastDigit=product%10;
            product=product/10;
            sum=sum+lastDigit;
        }
    }
}