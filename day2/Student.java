public class Student{
    private String name;
    private int rollno;
    private int age;

    public void setName(String name)
    {
        this.name = name;
    }
    public String getName()
    {
        return name;
    }
    public void setAge(int age)
    {
        if(age<0)
        {
            System.out.println("student is invalid");
        }
        else
        {
            this.age = age;
        }
    }
    public int getAge()
    {
        return age;
    }

     public void setRoll(int rollno)
    {
        this.rollno = rollno;
    }
    public int getRoll()
    {
        return rollno;
    }
}