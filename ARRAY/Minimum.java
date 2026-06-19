class Minimum
{
    public static void main(String[] args) 
    {
        int arr[]={2,5,6,8,9,5};
        int n=arr.length;
        int minimum=90;
        for(int i=0;i<n;i++)
        {
            if(arr[i]<minimum)
               minimum=arr[i];
        }
         System.out.println(minimum);
    }
}