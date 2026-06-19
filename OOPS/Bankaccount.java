class BankAccount
{
    private double balance;

    public void setBalance(double b)
    {
        balance = b;
    }

    public double getBalance()
    {
        return balance;
    }

    public static void main(String[] args)
    {
        BankAccount obj = new BankAccount();

        obj.setBalance(5000);
        System.out.println("Balance: " + obj.getBalance());
    }
}