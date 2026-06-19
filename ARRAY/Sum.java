import java.util.*;
class Sum
{
    static void SumArray(int n, int arr[])
    {
        int sum=0;
        for(int i=0;i<n;i++)
        {
            sum=sum+arr[i];
        }
        System.out.println(sum);

    }
    static Scanner sc= new Scanner(System.in);
    public static void main(String[] args) 
    {
        int n=sc.nextInt();
        int arr[]= new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }   
        SumArray(n,arr);
    }
}