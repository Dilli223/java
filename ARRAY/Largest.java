class Largest
{
    public static void main(String[] args) 
    {
        int arr[]={5,2,6,1,9,4};
        int n=arr.length;
        int largest=0;
        for(int i=0;i<n;i++)
        {
          if(largest<arr[i])
            largest=arr[i];
        }
        System.out.println(largest);   
    }
}