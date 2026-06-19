class MagicNumber
{
    public static boolean ismagic(int n)
    {
        while(n>9)
        {
            int sum=0;
            while(n>0)
            {
                int ld=n%10;
                sum=sum+ld;
                n=n/10;
            }
            System.out.println(sum);
            n=sum;
        }
    if(n==1)
       return true;
    else 
       return false;
    }
    public static void main(String[] args)
    {
        int n=288;
        boolean ans=ismagic(n);
        System.out.println(ans);

    }
}