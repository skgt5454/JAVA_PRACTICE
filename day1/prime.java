public class prime{
    public static boolean isprime(int a)
    {
        if(a == 1 || a == 0)
        {
            return false;
        }
        int res = 0;
        for(int i = 2;i<=a/2;i++)
        {
            if(a%i==0)
            {
                res++;
            }
        }
        if(a>1 && res==0)
        {
            return res == 0;
        }
        return res==0;
    }
    public static void main(String []args)
    {
        System.out.println(isprime(45));
    }
}