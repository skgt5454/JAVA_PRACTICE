public class sum{
    public static int sum(int a)
    {
       if(a == 0)
       {
        return 0;
       }
       return a + sum(a-1);
    }
    public static void main(String[] args)
    {
        int n = 40;
        int c = sum(40);
        System.out.println(c);
    }
}