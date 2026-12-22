class employee{
    int empid;
    String empname;
    int salary;

    employee(int empid,String empname,int salary)
    {
        this.empid=empid;
        this.empname=empname;
        this.salary=salary;
    }

    employee(int empid,String empname)
    {
        this.empid=empid;
        this.empname=empname;
    }
   public double salary( int l,double k)
    {
        return 0;
    }
    }

class permanentemployee extends  employee{
permanentemployee(int empid,String empname,int salary)
{
    super(empid,empname,salary);
}

public double salary()
{
    return this.salary+0.20*this.salary+0.1*this.salary+0.05*salary;
}

}
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                

class contractemployee extends  employee{

    contractemployee(int empid,String empname)
{
    super(empid,empname);
}

public double salary(int nodays,double dailyeage){
return nodays*dailyeage;
}
}

public class chatproblem5 {
    public static void main(String args[])
{

employee[] em=new employee[100];
em[0]=new contractemployee(123,"fdfdc");
System.out.println(em[0].salary(2,100));

}    
}
