import java.util.Scanner;

class employee{
    String name;
    
    int salary;
    int idd;
    static int id=1000;
    employee(String name,int salary)
    {   
        this.name=name;
        this.salary=salary;
         id++;
        this.idd=id;
    }
    static void  display()
    {
        System.out.println(id-1000);

    }

}
public class static3 {
    public static void main(String[] args) {
    employee m=new employee("saf", 1000);
    employee.display();  
  }
}
