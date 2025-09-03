package OOPs.Encapsulation;

import javax.xml.transform.Source;
import java.lang.reflect.Field;=

class
Empolyee{
    private double salary;
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
public class Encapsu {
    public static void main(String[] args) throws Exception{
        System.out.println("Hello");
        Empolyee emp=new Empolyee();
        Field fsalary=Empolyee.class.getDeclaredField("salary");
        fsalary.setAccessible(true);
        System.out.println(fsalary.get(emp));
    }
}
