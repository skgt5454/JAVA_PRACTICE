public class Student4{
     String name;
     int age;
    public Student4()
    {
        this("raj");
    }
    public Student4(String name,int age)
    {
        this.name = name;
        this.age = age;
    }
    public Student4(String name){
        this(name,20);
    }
    public Student4(int age)
    {
        this.age = age;
    }

}
