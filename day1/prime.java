public class prime{
    public static void main(String []args)
    {
        int res = 0;
        int n = 12;
        for(int i = 2;i<n/2;i++)
        {
            if(n%i==0)
            {
                res++;
            }
        }

        if(n>1 && res==0)
        {
            System.out.println("prime");
        }
        else
        {
            System.out.println("notprime");
        }

    }
}