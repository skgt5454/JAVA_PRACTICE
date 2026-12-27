public class Test2 {
public static void main(String []args)
{
    bankAccount b1 = new bankAccount();
    b1.setAccountNumber(15488622);
    b1.deposit(-10);
    b1.withdrawl(10);
    b1.deposit(100);
    b1.withdrawl(10);
    System.out.println(b1.getBalance());
}
}
