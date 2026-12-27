public class Student4{
    private String name;
    private int age;

    public Student4(String name,int age)
    {
        this.name = name;
        this.age = age;
    }
    public Student4(String name){
        this.name = name;
    }
    public Student4(int age)
    {
        this.age = age;
    }

    public String getName()
    {
        return name;
    }
    public int getAge()
    {
        return age;
    }
    public void setAge(int age)
    {
        this.age = age;
    }
    public void setNAme(String name)
    {
        this.name = name;
    }
}
