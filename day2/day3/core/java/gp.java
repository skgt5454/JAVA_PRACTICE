public class gp {
private String name;
private int age;
private boolean sp;

public String getName()
{
    return name;
}
public void setName(String name)
{
    this.name = name;
}
public int getAge()
{
    return age;
}
public void setAge(int age)
{
    this.age = age;
}

public boolean getSp()
{  
    return sp;
}

public gp()
{
    sp = false;
    System.out.println("gp constructor"); 
}

}