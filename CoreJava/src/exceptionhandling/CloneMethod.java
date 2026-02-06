package exceptionhandling;

class Employee implements Cloneable
{
    int id;
    String name;
    
    public Employee(int id, String name)
    {
        this.id = id;
        this.name = name;
    }
    
    @Override
    public Object clone() throws CloneNotSupportedException
    {
        return super.clone();
    }
}

public class CloneMethod
{
    public static void main(String[] args)
    {
        try
        {
            Employee e1 = new Employee(101, "Prathamesh");
            Employee e2 = (Employee) e1.clone();
            
            System.out.println(e1.id + " " + e1.name);
            System.out.println(e2.id + " " + e2.name);
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}
