public class main{
    public static void main(String[]args)
    {
        Cat a = new Cat();
        a.name = "bob";

        Cat cat = makecatnameuppercase(a);
        System.out.println(a.name);
        System.out.println(cat.name);
    }

    public static Cat makecatnameuppercase(Cat cat)
    {
        Cat newcat = new Cat();
        newcat.name= cat.name.toUpperCase();
        return newcat;
    }
}