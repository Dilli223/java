import java.util.*;
class Atm
{
    static Scanner sc =new Scanner(System.in);
    public static void main(String[] args) 
    {
        int option;
        do{
        System.out.println("1.Display Balance \n2.Deposit \n3.Withdrawal \n4.Exit");
        System.out.println("Enter the option");
        option =sc.nextInt();
        int balance=1000;
        switch(option)
        {
            case 1:
                System.out.println("The balance is: "+ balance);
                break;
            case 2:
                int amount;
                System.out.println("Enter the amount: ");
                amount= sc.nextInt();
                balance= balance+amount;
                System.out.println("The balance is :"+ balance);
                System.out.println("Deposit done successfully");
                break;
            case 3:
                System.out.println("Withdrawal amount: ");
                amount=sc.nextInt();
                if(amount<balance)
                   System.out.println("The balance is: "+ (balance-amount));
                else
                   System.out.println("Not having sufficient balance");
                break;
            case 4:
                System.out.println("Tata bye bye.....");
                break;

            default:
                System.out.print("Select the correct option");
        }
        }
        while(option!=4);

        
    }
}