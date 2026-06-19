import java.util.*;
class Calculator
{
    static Scanner sc= new Scanner(System.in);
    public static void main(String[] args)
    {
        int option,a,b;
        do
        {
        System.out.println("1.Addition \n2.Subraction \n3.Multiplication \n4.Division \n5.Exit");
        System.out.println("Enter the option");
        option= sc.nextInt();
        System.out.println("Enter the 1st number: ");
        a=sc.nextInt();
        System.out.println("Enter the 2nd number: ");
        b=sc.nextInt();

        switch(option)  
        {
            case 1:
                System.out.println("Addition: "+ a+b);
                break;
            case 2:
                System.out.println("Subraction: ");
                break;
            case 3:
                System.out.println("Multiplication: "+ a*b);
                break;
            case 4:
                System.out.println("Division: "+ a/b);
                break;
            case 5:
                System.out.println("Out");
                break;
            default:
                System.out.println("Select a correct option");
        }
        }
          while(option!=5);
    }
}