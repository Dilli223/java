import java.util.*;
class Bank
{
    private double balance;

    public  Bank(double intialbalance)
    {
        balance=intialbalance;
    }

    public void deposit(double amount)
    {
       balance=balance+amount;
    }

    public void withdraw(double amount)
    {
        if(amount<=balance)
           balance=balance-amount;
        else
           System.out.println("Insufficent balance");
    }

    double getbalance()
    {
        return balance;
    }

    void display()
    {
        System.out.println("Balance: "+ balance);

    }
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) 
    {
        Scanner sc =new Scanner(System.in);

        System.out.println("Balance: ");
        double balance=sc.nextDouble(); 

        Bank myacc=new Bank(balance);
        System.out.println("Deposit amount: ");  
        double dep=sc.nextDouble();
        myacc.deposit(dep);

        System.out.println("Withraw amount: ");
        double with = sc.nextDouble();
        myacc.withdraw(with);
        
        System.out.println("Balance: "+ myacc.getbalance());

        myacc.display();
        sc.close();
    }

}