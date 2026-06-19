 class  MyName
{
    public static void main(String[] args) throws Exception
    {
        int n=5;
        for(int i=0; i<n; i++)
        { 
            // D
            for(int j=0; j<n; j++)
            {
               if (i==0 && j!=n-1 || j==0 || i==n-1 && j!=n-1 || j==n-1 && i!=0 && i!=n-1) 
                  System.out.print("* ");
               else 
                  System.out.print("  ");
                  Thread.sleep(50);
            }
            System.out.print("  ");

               // I
            for(int j=0; j<n; j++)
            {
               if (i==0 || i==n-1 || j==n/2) 
                  System.out.print("* ");
               else 
                  System.out.print("  ");
                Thread.sleep(50);
            }
            System.out.print("  ");

           // L

            for(int j=0; j<n; j++)
            {
               if (j==0 || i==n-1 ) 
                  System.out.print("* ");
               else 
                  System.out.print("  ");
                Thread.sleep(50);
            }
            System.out.print("  ");
           

           // L

            for(int j=0; j<n; j++)
            {
               if (j==0 || i==n-1 ) 
                  System.out.print("* ");
               else 
                  System.out.print("  ");
                Thread.sleep(50);
            }
            System.out.print("  ");
            


           // I
            for(int j=0; j<n; j++)
            {
               if (i==0 || i==n-1 || j==n/2) 
                  System.out.print("* ");
               else 
                  System.out.print("  ");
                 Thread.sleep(50);
            }
            System.out.print("  ");
            

            System.out.println();
           

        }
    }
}