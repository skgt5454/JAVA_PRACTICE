public class factorial{
    public static void main(String []args)
    {
        int a = 5;
        int b = factorial(a);
        System.out.println(b);
    }
    public static int factorial(int n)
    {
        if(n == 1 || n == 0)
        {
            return 1;
        }
        return n* factorial(n-1);
    }
}