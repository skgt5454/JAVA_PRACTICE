public class bankAccount {
private int accountNumber;
private double balance;

public void deposit(double amount)
{
    if(amount>0)
    {
       balance+=amount;
       System.out.println("deposited: " + amount);
    }
    else
    {
        System.out.println("invalid amount");
    }
}

public void withdrawl(double amount)
{
    if(amount>0 && amount<=balance){
        balance-=amount;
        System.out.println("withdrawl amount : " + amount);
    }
    else
    {
        System.out.println("insufficient balance");
    }
}
public double getBalance()
{
    return balance;
}
public void setbalance(double balance)
{
    this.balance = balance;
}

public void setAccountNumber(int accountNumber)
{
    this.accountNumber = accountNumber;
}
public  getAccountNumber()
{
    return accountNumber;
}

}
